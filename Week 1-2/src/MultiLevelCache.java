import java.util.*;

public class MultiLevelCache {

    int L1_CAPACITY = 10000;
    int L2_CAPACITY = 100000;

    LinkedHashMap<String, String> L1 = new LinkedHashMap<String, String>(L1_CAPACITY, 0.75f, true) {
        protected boolean removeEldestEntry(Map.Entry<String, String> e) {
            return size() > L1_CAPACITY;
        }
    };

    LinkedHashMap<String, String> L2 = new LinkedHashMap<String, String>(L2_CAPACITY, 0.75f, true) {
        protected boolean removeEldestEntry(Map.Entry<String, String> e) {
            return size() > L2_CAPACITY;
        }
    };

    HashMap<String, String> L3 = new HashMap<>();

    int l1Hits = 0;
    int l2Hits = 0;
    int l3Hits = 0;

    MultiLevelCache() {
        L3.put("video_123", "Video Data 123");
        L3.put("video_456", "Video Data 456");
        L3.put("video_999", "Video Data 999");
    }

    String getVideo(String id) {

        if (L1.containsKey(id)) {
            l1Hits++;
            return "L1 Cache HIT → " + L1.get(id);
        }

        if (L2.containsKey(id)) {
            l2Hits++;
            String data = L2.get(id);
            L1.put(id, data);
            return "L1 MISS → L2 HIT → Promoted to L1";
        }

        if (L3.containsKey(id)) {
            l3Hits++;
            String data = L3.get(id);
            L2.put(id, data);
            return "L1 MISS → L2 MISS → L3 HIT → Added to L2";
        }

        return "Video not found";
    }

    void updateVideo(String id, String newData) {
        L3.put(id, newData);
        L1.remove(id);
        L2.remove(id);
    }

    void getStatistics() {
        int total = l1Hits + l2Hits + l3Hits;
        if (total == 0) total = 1;

        System.out.println("L1 Hit Rate: " + (l1Hits * 100.0 / total) + "%");
        System.out.println("L2 Hit Rate: " + (l2Hits * 100.0 / total) + "%");
        System.out.println("L3 Hit Rate: " + (l3Hits * 100.0 / total) + "%");
    }

    public static void main(String[] args) {

        MultiLevelCache cache = new MultiLevelCache();

        System.out.println(cache.getVideo("video_123"));
        System.out.println(cache.getVideo("video_123"));
        System.out.println(cache.getVideo("video_999"));

        cache.getStatistics();
    }
}