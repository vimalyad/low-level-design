package keyExtractor;

import entities.Request;

public class UserExtractor implements KeyExtractor {
    @Override
    public String extractKey(Request request) {
        return "USERID:" + request.getUserId();
    }
}
