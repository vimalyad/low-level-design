package keyExtractor;

import entities.Request;

public class LocationExtractor implements KeyExtractor {
    @Override
    public String extractKey(Request request) {
        return "Location:" + request.getLocation();
    }
}
