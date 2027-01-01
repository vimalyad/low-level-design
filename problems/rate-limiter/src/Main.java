import client.RateLimiter;
import entities.HttpRequest;
import entities.Request;
import entities.Response;
import factory.RateLimiterBuilder;

public class Main {

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Initializing Rate Limiter System ===");

        RateLimiter rateLimiter = new RateLimiterBuilder()
                .withAlgorithm("SLIDING_WINDOW")
                .withStore("IN_MEMORY")
                .withExtractor("USER_ID")
                .withLimit(3)
                .withWindowSize(2000)
                .build();

        Request userA_Req1 = new HttpRequest("UserA", "IND", "192.168.0.1", "/api/data");
        Request userA_Req2 = new HttpRequest("UserA", "IND", "192.168.0.1", "/api/data");
        Request userB_Req1 = new HttpRequest("UserB", "US", "10.0.0.1", "/api/data");

        System.out.println("\n--- Edge Case 1: Normal Traffic (Within Quota) ---");
        fireRequest("UserA (Req 1)", rateLimiter, userA_Req1);
        fireRequest("UserA (Req 2)", rateLimiter, userA_Req1);
        fireRequest("UserA (Req 3)", rateLimiter, userA_Req1);

        System.out.println("\n--- Edge Case 2: Exceeding Quota ---");
        fireRequest("UserA (Req 4)", rateLimiter, userA_Req2);

        System.out.println("\n--- Edge Case 3: User Isolation ---");
        fireRequest("UserB (Req 1)", rateLimiter, userB_Req1);

        System.out.println("\n--- Edge Case 4: Window Reset (Waiting for expiration) ---");
        System.out.println("Waiting for 2.1 seconds for the window to slide...");
        Thread.sleep(2100);

        fireRequest("UserA (Req 5 - After Sleep)", rateLimiter, userA_Req1);
    }

    private static void fireRequest(String label, RateLimiter rateLimiter, Request request) {
        Response response = rateLimiter.tryAcquire(request);
        if (response.isRateLimitExceeded()) {
            System.out.println("BLOCKED : " + label + " -> " + response.getResponse());
        } else {
            System.out.println("ALLOWED : " + label + " -> " + response.getResponse());
        }
    }
}
