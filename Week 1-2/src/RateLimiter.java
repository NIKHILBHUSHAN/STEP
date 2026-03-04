import java.util.*;

class TokenBucket {
    int tokens;
    int maxTokens;
    long lastRefill;
    int refillRate;

    TokenBucket(int maxTokens, int refillRate) {
        this.tokens = maxTokens;
        this.maxTokens = maxTokens;
        this.refillRate = refillRate;
        this.lastRefill = System.currentTimeMillis();
    }

    void refill() {
        long now = System.currentTimeMillis();
        long diff = (now - lastRefill) / 1000;
        int newTokens = (int) diff * refillRate;

        if (newTokens > 0) {
            tokens = Math.min(maxTokens, tokens + newTokens);
            lastRefill = now;
        }
    }

    boolean allowRequest() {
        refill();
        if (tokens > 0) {
            tokens--;
            return true;
        }
        return false;
    }
}

public class RateLimiter {

    HashMap<String, TokenBucket> clients = new HashMap<>();
    int maxTokens = 1000;
    int refillRate = 1000 / 3600;

    public String checkRateLimit(String clientId) {

        clients.putIfAbsent(clientId, new TokenBucket(maxTokens, refillRate));

        TokenBucket bucket = clients.get(clientId);

        if (bucket.allowRequest()) {
            return "Allowed (" + bucket.tokens + " requests remaining)";
        } else {
            return "Denied (0 requests remaining)";
        }
    }

    public String getRateLimitStatus(String clientId) {

        if (!clients.containsKey(clientId)) {
            return "No usage";
        }

        TokenBucket bucket = clients.get(clientId);
        int used = maxTokens - bucket.tokens;

        return "{used: " + used + ", limit: " + maxTokens + "}";
    }

    public static void main(String[] args) {

        RateLimiter limiter = new RateLimiter();

        System.out.println(limiter.checkRateLimit("abc123"));
        System.out.println(limiter.checkRateLimit("abc123"));
        System.out.println(limiter.getRateLimitStatus("abc123"));
    }
}