package tipone.buone.api.vehiclemanagement.common.base;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public class ResponseFactory {
    public static <T> ResponseEntity<ApiResponse> success(String message, T object) {
        return buildResponse(HttpStatus.OK, message, object);
    }

    public static ResponseEntity<ApiResponse> success(String message) {
        return buildResponse(HttpStatus.OK, message, null);
    }

    public static ResponseEntity<ApiResponse> created(String message) {
        return buildResponse(HttpStatus.CREATED, message, null);
    }

    public static <T> ResponseEntity<ApiResponse> buildResponse(HttpStatus status, String message, T object) {
        return ResponseEntity.status(status).body(
                ApiResponse.builder()
                        .code(status.value())
                        .status(status.name())
                        .message(message)
                        .object(object)
                        .build()
        );
    }
}