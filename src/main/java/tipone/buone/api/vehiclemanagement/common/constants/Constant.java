package tipone.buone.api.vehiclemanagement.common.constants;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class Constant {
    public static final Map<Class<?>, String> PREFIX_ENTITIES = Map.of(
    );
    public static final String DATE_TIME_PATTERN = "yyyy-MM-dd HH:mm:ss";
    public static final String TIMEZONE_VIETNAM = "Asia/Ho_Chi_Minh";
    public static final List<String> PUBLIC_ENDPOINTS = Arrays.asList(
            "/auth/login",
            "/auth/register",
            "/swagger-ui.html",
            "/v3/api-docs"
    );
    public static final Map<String, Duration> CACHE_DURATIONS = Map.of(
            "cacheOtp", Duration.ofMinutes(3),
            "cachedResendOtpRequestsPerDay", Duration.ofHours(24)
    );
}