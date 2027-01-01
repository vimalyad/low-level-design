package algorithm;

import store.types.FixedWindowStore;

import java.time.Instant;

public class FixedWindowAlgorithm implements RateLimitAlgorithm {
    private final int limit;
    private final long windowSizeMillis;
    private final FixedWindowStore store;

    public FixedWindowAlgorithm(int limit, long windowSizeMillis, FixedWindowStore store) {
        this.limit = limit;
        this.windowSizeMillis = windowSizeMillis;
        this.store = store;
    }

    @Override
    public boolean allowRequest(String key) {
        long now = Instant.now().toEpochMilli();
        long windowStart = (now / windowSizeMillis) * windowSizeMillis;
        String windowKey = key + ":" + windowStart;
        return store.incrementAndGet(windowKey, windowSizeMillis) <= limit;
    }
}
