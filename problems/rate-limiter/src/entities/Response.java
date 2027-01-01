package entities;

public interface Response<T> {
    boolean isRateLimitExceeded();
    T getResponse();
}
