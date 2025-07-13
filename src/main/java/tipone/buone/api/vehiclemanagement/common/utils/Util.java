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

    /**
     * Generates a random numeric string of the specified length using a cryptographically secure random generator.
     * <p>
     * This method draws {@code length} random integers in the range [0, NUMBERS.length()), maps each integer
     * to the corresponding character in the {@code NUMBERS} string (e.g., '0'–'9'), and concatenates them
     * into a single {@code String}.
     * </p>
     *
     * @param length the desired length of the random numeric string; must be non-negative
     * @return a {@code String} of length {@code length} consisting of randomly selected digits
     * @throws IllegalArgumentException if {@code length} is negative
     */
    public static String randomNumbers(int length){
        return SECURE_RANDOM.ints(length,0,NUMBERS.length())
                .mapToObj(NUMBERS::charAt)
                .map(Object::toString)
                .collect(Collectors.joining());
    }
}