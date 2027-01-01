package store.types;

public interface FixedWindowStore {
    long incrementAndGet(String key, long windowSize);
}
