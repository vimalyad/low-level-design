package store;

import store.types.FixedWindowStore;
import store.types.SlidingWindowStore;

public interface RateLimitStore extends FixedWindowStore, SlidingWindowStore {
}
