package keyExtractor;

import entities.Request;

public class EndpointExtractor implements KeyExtractor {

    @Override
    public String extractKey(Request request) {
        return "ENDPOINT:" + request.getEndpoint();
    }
}
