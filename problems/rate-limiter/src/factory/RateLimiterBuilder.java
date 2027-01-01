package factory;

import algorithm.RateLimitAlgorithm;
import client.ApplicationRateLimiter;
import client.RateLimiter;
import db.ApplicationRepository;
import db.MockDbCall;
import keyExtractor.KeyExtractor;
import store.RateLimitStore;

public class RateLimiterBuilder {
    private String algorithmType;
    private String storeType;
    private String extractorType;

    private int windowSizeMillis;
    private int limit;

    public RateLimiterBuilder withAlgorithm(String algorithmType) {
        this.algorithmType = algorithmType;
        return this;
    }

    public RateLimiterBuilder withStore(String storeType) {
        this.storeType = storeType;
        return this;
    }

    public RateLimiterBuilder withExtractor(String extractorType) {
        this.extractorType = extractorType;
        return this;
    }

    public RateLimiterBuilder withWindowSize(int windowSize) {
        this.windowSizeMillis = windowSize;
        return this;
    }

    public RateLimiterBuilder withLimit(int limit) {
        this.limit = limit;
        return this;
    }

    public RateLimiter build() {
        RateLimitStore store = StoreFactory.getStore(storeType);
        KeyExtractor extractor = ExtractorFactory.getExtractor(extractorType);
        RateLimitAlgorithm algorithm = AlgorithmFactory.createAlgorithm(algorithmType, limit, windowSizeMillis, store);
        ApplicationRepository db = new MockDbCall();
        return new ApplicationRateLimiter(algorithm, extractor, db);
    }
}
