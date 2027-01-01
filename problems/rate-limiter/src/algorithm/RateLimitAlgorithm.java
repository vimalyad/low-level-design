package algorithm;

public interface RateLimitAlgorithm {
    boolean allowRequest(String key);
}
