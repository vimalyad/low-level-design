package factory;

import enums.StoreType;
import store.RateLimitStore;
import store.impl.InMemoryStore;

public class StoreFactory {
    public static RateLimitStore getStore(String typeStr) {
        StoreType type = StoreType.valueOf(typeStr.toUpperCase());
        if (type == StoreType.IN_MEMORY) {
            return new InMemoryStore();
        }
        throw new IllegalArgumentException("Unknown store: " + typeStr);
    }

    private StoreFactory() {}
}
