package client;

import algorithm.RateLimitAlgorithm;
import db.ApplicationRepository;
import entities.HttpResponse;
import entities.Request;
import entities.Response;
import keyExtractor.KeyExtractor;

public class ApplicationRateLimiter implements RateLimiter {

    private final RateLimitAlgorithm algorithm;
    private final KeyExtractor keyExtractor;
    private final ApplicationRepository applicationRepository;

    public ApplicationRateLimiter(RateLimitAlgorithm algorithm, KeyExtractor keyExtractor, ApplicationRepository applicationRepository) {
        this.algorithm = algorithm;
        this.keyExtractor = keyExtractor;
        this.applicationRepository = applicationRepository;
    }

    @Override
    public Response<String> tryAcquire(Request request) {
        String key = keyExtractor.extractKey(request);
        boolean isAllowed = algorithm.allowRequest(key);
        String response = isAllowed ? applicationRepository.mockApi() : "Too many requests";
        return new HttpResponse(!isAllowed, response);
    }
}
