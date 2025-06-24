package tipone.buone.api.vehiclemanagement.models.entities.base;

import java.util.UUID;

public class UUIDWithPrefix {
    public static String generatedUUIDWithPrefix(String prefix){
        return prefix + UUID.randomUUID();
    }
}
