package tipone.buone.api.vehiclemanagement.common.constants;

import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Map;

public class Constant {
    public static final Map<Class<?>, String> PREFIX_ENTITIES = Map.of(
    );

    public static final ZoneId VIETNAM_ZONE_ID = ZoneId.of("Asia/Ho_Chi_Minh");

    public static final DateTimeFormatter ISO_VIETNAM_FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ssXXX")
                    .withZone(VIETNAM_ZONE_ID);
}
