package tipone.buone.api.vehiclemanagement.common.utils;

import tipone.buone.api.vehiclemanagement.common.constants.Constant;
import tipone.buone.api.vehiclemanagement.common.constants.MessageConstant;

import java.security.SecureRandom;
import java.util.stream.Collectors;

public class Util {
    private static final String ALPHANUMERIC = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
    private static final String NUMBERS = "0123456789";
    private static final SecureRandom SECURE_RANDOM = new SecureRandom();

    public static String getPrefix(Class<?> className){
        String prefix = Constant.PREFIX_ENTITIES.get(className);
        if(prefix == null){
            throw new IllegalArgumentException(MessageConstant.ERROR_NOT_FOUND_PREFIX_ENTITY);
        }
        return prefix;
    }

    public static String randomAlphaNumber(int length){
        return SECURE_RANDOM.ints(length,0,ALPHANUMERIC.length())
                .mapToObj(ALPHANUMERIC::charAt)
                .map(Object::toString)
                .collect(Collectors.joining());
    }

    public static String randomNumber(int length){
        return SECURE_RANDOM.ints(length,0,NUMBERS.length())
                .mapToObj(NUMBERS::charAt)
                .map(Object::toString)
                .collect(Collectors.joining());
    }
}