package tipone.buone.api.vehiclemanagement.exceptions;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ExceptionResponse {
        private String timestamp;
        private String path;
        private int code;
        private String status;
        private Object message;
}
