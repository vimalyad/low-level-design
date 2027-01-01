package factory;

import algorithm.FixedWindowAlgorithm;
import algorithm.RateLimitAlgorithm;
import algorithm.SlidingWindowLogAlgorithm;
import enums.AlgorithmType;
import store.RateLimitStore;

public class AlgorithmFactory {
    private AlgorithmFactory() {
    }

    public static RateLimitAlgorithm createAlgorithm(String algorithmName, int limit, int windowSizeMillis, RateLimitStore rateLimitStore) {
        AlgorithmType type = AlgorithmType.valueOf(algorithmName);
        return switch (type) {
            case FIXED_WINDOW -> new FixedWindowAlgorithm(limit, windowSizeMillis, rateLimitStore);
            case SLIDING_WINDOW -> new SlidingWindowLogAlgorithm(limit, windowSizeMillis, rateLimitStore);
        };
    }
}
