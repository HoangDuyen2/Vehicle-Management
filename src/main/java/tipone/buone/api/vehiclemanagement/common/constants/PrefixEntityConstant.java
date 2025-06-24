package tipone.buone.api.vehiclemanagement.common.constants;

import tipone.buone.api.vehiclemanagement.exceptions.EntityPrefixNotFoundException;
import tipone.buone.api.vehiclemanagement.models.entities.Product;

import java.util.HashMap;
import java.util.Map;

public class PrefixEntityConstant {
    private static final Map<Class<?>, String> PREFIX_MAP = new HashMap<>();

    static {
        PREFIX_MAP.put(Product.class, "PRO_");
    }

    public static String getPrefix(Class<?> className){
        String prefix = PREFIX_MAP.get(className);
        if(prefix == null){
            throw new EntityPrefixNotFoundException(MessageConstant.ERROR_NOT_FOUND_PREFIX_ENTITY);
        }
        return prefix;
    }
}
