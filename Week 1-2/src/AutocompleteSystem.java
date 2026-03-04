import java.util.*;

class TrieNode {
    HashMap<Character, TrieNode> children = new HashMap<>();
    boolean end = false;
}

public class AutocompleteSystem {

    TrieNode root = new TrieNode();
    HashMap<String, Integer> freq = new HashMap<>();

    public void insert(String query) {
        TrieNode node = root;
        for (char c : query.toCharArray()) {
            node.children.putIfAbsent(c, new TrieNode());
            node = node.children.get(c);
        }
        node.end = true;
        freq.put(query, freq.getOrDefault(query, 0) + 1);
    }

    public List<String> search(String prefix) {
        TrieNode node = root;

        for (char c : prefix.toCharArray()) {
            if (!node.children.containsKey(c)) return new ArrayList<>();
            node = node.children.get(c);
        }

        List<String> results = new ArrayList<>();
        dfs(node, prefix, results);

        PriorityQueue<String> pq = new PriorityQueue<>(
                (a, b) -> freq.get(b) - freq.get(a)
        );

        pq.addAll(results);

        List<String> top = new ArrayList<>();
        int k = 0;

        while (!pq.isEmpty() && k < 10) {
            top.add(pq.poll() + " (" + freq.get(pq.peek()) + ")");
            k++;
        }

        return top;
    }

    void dfs(TrieNode node, String word, List<String> list) {
        if (node.end) list.add(word);

        for (char c : node.children.keySet()) {
            dfs(node.children.get(c), word + c, list);
        }
    }

    public void updateFrequency(String query) {
        freq.put(query, freq.getOrDefault(query, 0) + 1);
    }

    public static void main(String[] args) {

        AutocompleteSystem system = new AutocompleteSystem();

        system.insert("java tutorial");
        system.insert("javascript");
        system.insert("java download");
        system.insert("java tutorial");
        system.insert("java tutorial");

        System.out.println(system.search("jav"));

        system.updateFrequency("java 21 features");
        system.updateFrequency("java 21 features");
        system.updateFrequency("java 21 features");
    }
}
