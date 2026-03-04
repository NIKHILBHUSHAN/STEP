import java.util.*;

public class PlagiarismDetector {

    HashMap<String, Set<String>> index = new HashMap<>();
    HashMap<String, List<String>> documents = new HashMap<>();
    int N = 5;

    public List<String> generateNGrams(String text) {
        String[] words = text.toLowerCase().split("\\s+");
        List<String> ngrams = new ArrayList<>();

        for (int i = 0; i <= words.length - N; i++) {
            StringBuilder sb = new StringBuilder();
            for (int j = 0; j < N; j++) {
                sb.append(words[i + j]).append(" ");
            }
            ngrams.add(sb.toString().trim());
        }

        return ngrams;
    }

    public void addDocument(String docId, String text) {
        List<String> ngrams = generateNGrams(text);
        documents.put(docId, ngrams);

        for (String gram : ngrams) {
            index.putIfAbsent(gram, new HashSet<>());
            index.get(gram).add(docId);
        }
    }

    public void analyzeDocument(String docId, String text) {
        List<String> ngrams = generateNGrams(text);
        Map<String, Integer> matchCount = new HashMap<>();

        for (String gram : ngrams) {
            if (index.containsKey(gram)) {
                for (String otherDoc : index.get(gram)) {
                    matchCount.put(otherDoc, matchCount.getOrDefault(otherDoc, 0) + 1);
                }
            }
        }

        System.out.println("Extracted " + ngrams.size() + " n-grams");

        for (String doc : matchCount.keySet()) {
            int matches = matchCount.get(doc);
            double similarity = (matches * 100.0) / ngrams.size();
            System.out.println("Found " + matches + " matching n-grams with " + doc);
            System.out.println("Similarity: " + String.format("%.1f", similarity) + "%");
        }
    }

    public static void main(String[] args) {

        PlagiarismDetector detector = new PlagiarismDetector();

        detector.addDocument("essay_089.txt",
                "machine learning is a field of artificial intelligence that focuses on data driven models");

        detector.addDocument("essay_092.txt",
                "machine learning is a field of artificial intelligence that focuses on data driven models and algorithms");

        detector.analyzeDocument("essay_123.txt",
                "machine learning is a field of artificial intelligence that focuses on data driven models and algorithms");
    }
}