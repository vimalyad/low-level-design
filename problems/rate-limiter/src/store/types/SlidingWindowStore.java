package store.types;

public interface SlidingWindowStore {
    long addAndGetRecentWindowCount(String key, long now, long windowStart);
}
