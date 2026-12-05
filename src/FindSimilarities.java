import java.io.*;
import java.util.*;

/**
 * @author PUT YOUR NAME HERE
 * @date Spring 2026, Compsci 201
 * 
 * Find related words via cosine similarity
 * of associated word vectors
 */

public class FindSimilarities {

    private Map<String, double[]> myVectors;

    public FindSimilarities(){
        myVectors = new HashMap<>();
    }

    /**
     * Find n words that are the closet/semantically similar to key
     * @param key is the word used for similarity search
     * @param n is number of words returned
     * @return top n WordDouble values (string and cosine similarity) ordered
     * by closeness (closest first in returned list)
     */
    public List<WordDouble> getSimilar(String key, int n) {
        if (! myVectors.containsKey(key)) {
            return new ArrayList<>();
        }
        double[] target = myVectors.get(key);
        List<WordDouble> all = new ArrayList<>();
        for (String word : myVectors.keySet()) {
            if (word.equals(key)) continue;
            double sim = VectorUtils.cosineSimilarity(target, myVectors.get(word));
            all.add(new WordDouble(word, sim));
        }
        all.sort((a, b) -> Double.compare(b.measure, a.measure));
        return new ArrayList<>(all.subList(0, Math.min(n, all.size())));
    }
    
    /**
     * Read the fileName which is in csv format, first value on a line
     * is a String, next N values are the vector for this word. Every line
     * in the file will be formatted with a String and then N values, all
     * comma separated.
     * 
     * Store values read in instance variables to make calling
     * getSimilar possible.
     * 
     * @param fileName contains properly formatted data
     * @throws IOException if file cannot be read
     */
    public void read(String fileName) throws IOException {
        myVectors.clear();
        Scanner scan = new Scanner(new File(fileName));
        while (scan.hasNextLine()) {
            String line = scan.nextLine().trim();
            if (line.isEmpty()) continue;
            String[] parts = line.split(",");
            double[] vec = new double[parts.length - 1];
            for (int k = 1; k < parts.length; k++) {
                vec[k - 1] = Double.parseDouble(parts[k].trim());
            }
            myVectors.put(parts[0].trim(), vec);
        }
        scan.close();
    }

    public static void main(String[] args) throws IOException {
        FindSimilarities rpp = new FindSimilarities();
        String fname = "data/w2vemo.csv";
        rpp.read(fname);
        List<WordDouble> list = rpp.getSimilar("worried", 3);
        System.out.println(list);
    }
}
