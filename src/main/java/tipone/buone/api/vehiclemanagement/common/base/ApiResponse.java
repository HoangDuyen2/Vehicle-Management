package tipone.buone.api.vehiclemanagement.common.base;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponse<T> {
    private int code;
    private String status;
    private String message;
    private T data;

    public ApiResponse(String message, T data) {
        this.code = HttpStatus.OK.value();
        this.status = HttpStatus.OK.name();
        this.message = message;
        this.data = data;
    }
}