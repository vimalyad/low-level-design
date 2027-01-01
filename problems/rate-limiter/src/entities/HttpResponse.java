package entities;

public class HttpResponse implements Response<String> {

    private final boolean isRateLimitExceeded;
    private final String response;

    public HttpResponse(boolean isRateLimitExceeded, String response) {
        this.isRateLimitExceeded = isRateLimitExceeded;
        this.response = response;
    }

    @Override
    public boolean isRateLimitExceeded() {
        return isRateLimitExceeded;
    }

    @Override
    public String getResponse() {
        return response;
    }
}
