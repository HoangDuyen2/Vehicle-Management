package tipone.buone.api.vehiclemanagement.common.constants;

import tipone.buone.api.vehiclemanagement.models.entities.User;

import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Map;

public class Constant {
    public static final Map<Class<?>, String> PREFIX_ENTITIES = Map.of(
            User.class, "ACC_"
    );
    public static final String DATE_TIME_PATTERN = "yyyy-MM-dd HH:mm:ss";
    public static final String TIMEZONE_VIETNAM = "Asia/Ho_Chi_Minh";
}
