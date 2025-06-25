package tipone.buone.api.vehiclemanagement.exceptions.handlers;

import java.nio.file.AccessDeniedException;
import java.time.LocalDateTime;
import java.util.Map;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ValidationException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import tipone.buone.api.vehiclemanagement.exceptions.AppException;
import tipone.buone.api.vehiclemanagement.exceptions.ErrorCode;
import tipone.buone.api.vehiclemanagement.exceptions.ExceptionResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    // ❗️Bắt tất cả lỗi chưa xử lý
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ExceptionResponse> handleGenericException(Exception exception, HttpServletRequest request) {
        log.error("Unhandled exception: ", exception);
        ErrorCode errorCode = ErrorCode.UNCATEGORIZED_EXCEPTION;

        return ResponseEntity.status(errorCode.getHttpStatus())
                .body(buildErrorResponse(errorCode, request.getRequestURI(), errorCode.getMessage()));
    }

    @ExceptionHandler(AppException.class)
    public ResponseEntity<ExceptionResponse> handleAppException(AppException exception, HttpServletRequest request) {
        ErrorCode errorCode = exception.getErrorCode();

        return ResponseEntity.status(errorCode.getHttpStatus())
                .body(buildErrorResponse(errorCode, request.getRequestURI(), errorCode.getMessage()));
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ExceptionResponse> handleAccessDenied(AccessDeniedException exception, HttpServletRequest request) {
        ErrorCode errorCode = ErrorCode.UNAUTHORIZED;

        return ResponseEntity.status(errorCode.getHttpStatus())
                .body(buildErrorResponse(errorCode, request.getRequestURI(), errorCode.getMessage()));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ExceptionResponse> handleValidation(MethodArgumentNotValidException exception, HttpServletRequest request) {
        String enumKey = exception.getFieldError().getDefaultMessage();
        ErrorCode errorCode = ErrorCode.VALIDATION_FAILED;
        Map<String, Object> attributes = null;

        try {
            errorCode = ErrorCode.valueOf(enumKey);
            var constraintViolation = exception.getBindingResult()
                    .getAllErrors()
                    .getFirst()
                    .unwrap(ConstraintViolation.class);
            attributes = constraintViolation.getConstraintDescriptor().getAttributes();
            log.info("Constraint attributes: {}", attributes);
        } catch (IllegalArgumentException | ValidationException e) {
            log.warn("No matching ErrorCode found or unwrap failed.: {}", e.getMessage());
        }

        String finalMessage = errorCode.getMessage();
        if (attributes != null) {
            finalMessage = mapAttribute(errorCode.getMessage(), attributes);
        }

        return ResponseEntity.status(errorCode.getHttpStatus())
                .body(buildErrorResponse(errorCode, request.getRequestURI(), finalMessage));
    }

    private String mapAttribute(String message, Map<String, Object> attributes) {
        if (attributes == null || attributes.isEmpty()) return message;

        for (Map.Entry<String, Object> entry : attributes.entrySet()) {
            String placeholder = "{" + entry.getKey() + "}";
            if (message.contains(placeholder)) {
                String value = entry.getValue() != null ? entry.getValue().toString() : "";
                message = message.replace(placeholder, value);
            }
        }
        return message;
    }

    private ExceptionResponse buildErrorResponse(ErrorCode errorCode, String path, Object message) {
        return ExceptionResponse.builder()
                .timestamp(LocalDateTime.now().toString())
                .path(path)
                .code(errorCode.getCode())
                .status(errorCode.getHttpStatus().name())
                .message(message)
                .build();
    }
}
