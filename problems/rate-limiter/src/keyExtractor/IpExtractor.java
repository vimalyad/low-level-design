package keyExtractor;

import entities.Request;

public class IpExtractor implements KeyExtractor {
    @Override
    public String extractKey(Request request) {
        return "IP:" + request.getIpAddress();
    }
}
