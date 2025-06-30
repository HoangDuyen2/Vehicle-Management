package tipone.buone.api.vehiclemanagement.common.utils;

import tipone.buone.api.vehiclemanagement.common.constants.Constant;
import tipone.buone.api.vehiclemanagement.common.constants.MessageConstant;

import java.security.SecureRandom;
import java.util.stream.Collectors;

public class Util {
    private static final String ALPHA_NUMBERS = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
    private static final SecureRandom RANDOM = new SecureRandom();

    public static String getPrefix(Class<?> className){
        String prefix = Constant.PREFIX_ENTITIES.get(className);
        if(prefix == null){
            throw new IllegalArgumentException(MessageConstant.ERROR_NOT_FOUND_PREFIX_ENTITY);
        }
        return prefix;
    }

    public static String randomAlphaNumber(int length){
        return RANDOM.ints(length,0,ALPHA_NUMBERS.length())
                .mapToObj(ALPHA_NUMBERS::charAt)
                .map(Object::toString)
                .collect(Collectors.joining());
    }
}
