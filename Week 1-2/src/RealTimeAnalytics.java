import java.util.*;

class Event {
    String url;
    String userId;
    String source;

    Event(String url, String userId, String source) {
        this.url = url;
        this.userId = userId;
        this.source = source;
    }
}

public class RealTimeAnalytics {

    HashMap<String, Integer> pageViews = new HashMap<>();
    HashMap<String, HashSet<String>> uniqueVisitors = new HashMap<>();
    HashMap<String, Integer> trafficSources = new HashMap<>();

    public void processEvent(Event e) {

        pageViews.put(e.url, pageViews.getOrDefault(e.url, 0) + 1);

        uniqueVisitors.putIfAbsent(e.url, new HashSet<>());
        uniqueVisitors.get(e.url).add(e.userId);

        trafficSources.put(e.source, trafficSources.getOrDefault(e.source, 0) + 1);
    }

    public void getDashboard() {

        PriorityQueue<Map.Entry<String, Integer>> pq =
                new PriorityQueue<>((a, b) -> b.getValue() - a.getValue());

        pq.addAll(pageViews.entrySet());

        System.out.println("Top Pages:");

        int count = 0;

        while (!pq.isEmpty() && count < 10) {
            Map.Entry<String, Integer> entry = pq.poll();
            String url = entry.getKey();
            int views = entry.getValue();
            int unique = uniqueVisitors.get(url).size();

            System.out.println((count + 1) + ". " + url + " - " + views + " views (" + unique + " unique)");
            count++;
        }

        System.out.println("\nTraffic Sources:");
        for (String src : trafficSources.keySet()) {
            System.out.println(src + " : " + trafficSources.get(src));
        }
    }

    public static void main(String[] args) {

        RealTimeAnalytics system = new RealTimeAnalytics();

        system.processEvent(new Event("/article/breaking-news", "user_123", "google"));
        system.processEvent(new Event("/article/breaking-news", "user_456", "facebook"));
        system.processEvent(new Event("/sports/championship", "user_111", "google"));
        system.processEvent(new Event("/sports/championship", "user_222", "direct"));
        system.processEvent(new Event("/sports/championship", "user_333", "google"));

        system.getDashboard();
    }
}