package tipone.buone.api.vehiclemanagement.common.utils;

import java.security.SecureRandom;
import java.util.stream.Collectors;

public class RandomUtil {
    private static final String ALPHA_NUMBERS = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
    private static final SecureRandom RANDOM = new SecureRandom();

    public static String randomAlphaNumber(int length){
        return RANDOM.ints(length,0,ALPHA_NUMBERS.length())
                .mapToObj(ALPHA_NUMBERS::charAt)
                .map(Object::toString)
                .collect(Collectors.joining());
    }
}
