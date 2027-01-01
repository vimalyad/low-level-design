package algorithm;

import store.types.SlidingWindowStore;

import java.time.Instant;

public class SlidingWindowLogAlgorithm implements RateLimitAlgorithm {
    private final int limit;
    private final long windowSizeMillis;
    private final SlidingWindowStore store;

    public SlidingWindowLogAlgorithm(int limit, long windowSizeMillis, SlidingWindowStore store) {
        this.limit = limit;
        this.windowSizeMillis = windowSizeMillis;
        this.store = store;
    }

    @Override
    public boolean allowRequest(String key) {
        long now = Instant.now().toEpochMilli();
        long windowStart = now - windowSizeMillis;
        return store.addAndGetRecentWindowCount(key, now, windowStart) <= limit;
    }
}
