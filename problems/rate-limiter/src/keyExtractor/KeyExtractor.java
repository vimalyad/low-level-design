package keyExtractor;


import entities.Request;

public interface KeyExtractor {
    String extractKey(Request request);
}
