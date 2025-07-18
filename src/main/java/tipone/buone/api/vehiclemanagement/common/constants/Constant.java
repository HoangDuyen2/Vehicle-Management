package tipone.buone.api.vehiclemanagement.common.constants;

import tipone.buone.api.vehiclemanagement.models.entities.Account;
import tipone.buone.api.vehiclemanagement.models.entities.RefreshToken;
import tipone.buone.api.vehiclemanagement.models.entities.Role;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class Constant {
    public static final Map<Class<?>, String> PREFIX_ENTITIES = Map.of(
            Account.class, "ACC",
            RefreshToken.class, "RTK",
            Role.class, "ROL"
    );
    public static final String DATE_TIME_PATTERN = "yyyy-MM-dd HH:mm:ss";
    public static final String TIMEZONE_VIETNAM = "Asia/Ho_Chi_Minh";
    public static final List<String> PUBLIC_ENDPOINTS = Arrays.asList(
            "/auth/login",
            "/auth/register",
            "/swagger-ui.html",
            "/v3/api-docs"
    );
    public static final String REFRESH_TOKEN = "Refresh-Token";
}