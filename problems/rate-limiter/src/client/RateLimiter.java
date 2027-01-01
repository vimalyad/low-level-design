package client;

import entities.Request;
import entities.Response;

public interface RateLimiter {
    Response tryAcquire(Request request);
}
