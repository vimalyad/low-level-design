package factory;

import enums.ExtractorType;
import keyExtractor.*;

public class ExtractorFactory {
    public static KeyExtractor getExtractor(String typeStr) {
        ExtractorType type = ExtractorType.valueOf(typeStr.toUpperCase());
        return switch (type) {
            case IP_ADDRESS -> new IpExtractor();
            case USER_ID -> new UserExtractor();
            case LOCATION -> new LocationExtractor();
            case ENDPOINT -> new EndpointExtractor();
        };
    }

    private ExtractorFactory() {
    }
}
