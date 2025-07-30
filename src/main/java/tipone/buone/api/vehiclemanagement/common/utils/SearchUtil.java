package tipone.buone.api.vehiclemanagement.common.utils;

public class SearchUtil {
    public static String buildSearchKeyword(String input) {
        if (input == null || input.isBlank()) return null;
        return "%" + input.toLowerCase()
                .replace("\\", "\\\\")
                .replace("%", "\\%")
                .replace("_", "\\_") + "%";
    }
}