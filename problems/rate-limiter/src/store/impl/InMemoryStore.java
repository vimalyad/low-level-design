package store.impl;

import store.RateLimitStore;

import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;

public class InMemoryStore implements RateLimitStore {

    private final Map<String, AtomicLong> fixedWindowCounters = new ConcurrentHashMap<>();
    private final Map<String, Queue<Long>> slidingWindowLogs = new ConcurrentHashMap<>();

    @Override
    public long incrementAndGet(String key, long windowSizeMillis) {
        return fixedWindowCounters
                .computeIfAbsent(key, k -> new AtomicLong(0))
                .incrementAndGet();
    }

    @Override
    public long addAndGetRecentWindowCount(String key, long now, long windowStart) {
        Queue<Long> requestTimestamps = slidingWindowLogs.computeIfAbsent(key, k -> new ConcurrentLinkedQueue<>());
        synchronized (requestTimestamps) {
            while (!requestTimestamps.isEmpty() && requestTimestamps.peek() <= windowStart) {
                requestTimestamps.poll();
            }
            requestTimestamps.add(now);
            return requestTimestamps.size();
        }
    }
}
