package tipone.buone.api.vehiclemanagement.common.base;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponse {
    private int code;
    private String status;
    private String message;
    private Object object;

    public ApiResponse(String message, Object object) {
        this.code = HttpStatus.OK.value();
        this.status = HttpStatus.OK.name();
        this.message = message;
        this.object = object;
    }

    public ApiResponse(String message) {
        this.code = HttpStatus.OK.value();
        this.status = HttpStatus.OK.name();
        this.message = message;
    }
}