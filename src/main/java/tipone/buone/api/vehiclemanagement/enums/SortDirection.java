package tipone.buone.api.vehiclemanagement.enums;

import lombok.Getter;

@Getter
public enum SortDirection {
    asc("asc"),
    desc("desc");

    private final String value;

    SortDirection(String value) {
        this.value = value;
    }
}