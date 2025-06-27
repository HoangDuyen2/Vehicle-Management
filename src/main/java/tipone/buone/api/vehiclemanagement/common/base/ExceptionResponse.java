package tipone.buone.api.vehiclemanagement.common.base;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;
import tipone.buone.api.vehiclemanagement.common.constants.Constant;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ExceptionResponse {
        @JsonFormat(pattern = Constant.DATE_TIME_PATTERN, timezone = Constant.TIMEZONE_VIETNAM)
        private String timestamp;
        private String path;
        private int code;
        private String status;
        private Object message;
}