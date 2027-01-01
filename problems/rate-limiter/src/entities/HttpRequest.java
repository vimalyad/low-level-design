package entities;

public class HttpRequest implements Request {
    private final String userId;
    private final String location;
    private final String ipAddress;
    private final String endpoint;


    public HttpRequest(String userId, String location, String ipAddress, String endpoint) {
        this.userId = userId;
        this.location = location;
        this.endpoint = endpoint;
        this.ipAddress = ipAddress;
    }

    @Override
    public String getIpAddress() {
        return ipAddress;
    }

    @Override
    public String getUserId() {
        return userId;
    }

    @Override
    public String getLocation() {
        return location;
    }

    @Override
    public String getEndpoint() {
        return endpoint;
    }
}
