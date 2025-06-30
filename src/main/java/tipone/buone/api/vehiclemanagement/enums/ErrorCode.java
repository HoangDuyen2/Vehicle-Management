package tipone.buone.api.vehiclemanagement.enums;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public enum ErrorCode {

    // === 1. Authentication & Authorization ===
    UNAUTHENTICATED("Unauthenticated", HttpStatus.UNAUTHORIZED),
    UNAUTHORIZED("You do not have permission", HttpStatus.FORBIDDEN),
    INVALID_CREDENTIALS("Username or password is incorrect", HttpStatus.UNAUTHORIZED),
    ACCOUNT_LOCKED("Your account is locked", HttpStatus.UNAUTHORIZED),
    UNVERIFIED_ACCOUNT("Account is not verified", HttpStatus.UNAUTHORIZED),

    // === 2. Validation Errors ===
    VALIDATION_ERROR("Invalid input data", HttpStatus.BAD_REQUEST),
    USERNAME_INVALID("Username is invalid or too short", HttpStatus.BAD_REQUEST),
    PASSWORD_INVALID("Password is invalid or too short", HttpStatus.BAD_REQUEST),
    EMAIL_INVALID("Email is blank or has invalid format", HttpStatus.BAD_REQUEST),
    PHONE_INVALID("Phone number is blank or has invalid format", HttpStatus.BAD_REQUEST),
    ADDRESS_INVALID("Address must not be blank", HttpStatus.BAD_REQUEST),
    INVALID_OTP("OTP is invalid", HttpStatus.BAD_REQUEST),

    // === 3. Business Logic Errors ===
    OPERATION_NOT_ALLOWED("Operation is not allowed", HttpStatus.NOT_ACCEPTABLE ),
    INSUFFICIENT_STOCK("Insufficient stock for product %s", HttpStatus.CONFLICT),
    ACCOUNT_HAS_ORDERS("Account has orders and cannot be deleted", HttpStatus.CONFLICT),
    CATEGORY_HAS_PRODUCTS("Please delete related products before deleting the category", HttpStatus.CONFLICT),
    BRAND_HAS_PRODUCTS("Please delete related products before deleting the brand", HttpStatus.CONFLICT),

    // === 4. Resource / Data Not Found or Conflicts ===
    RESOURCE_NOT_FOUND("%s not found", HttpStatus.NOT_FOUND),
    RESOURCE_ALREADY_EXISTS("%s already exists", HttpStatus.CONFLICT),

    // === 5. External Services / Upload Errors ===
    UPLOAD_FAILED("Failed to upload file", HttpStatus.NOT_IMPLEMENTED),
    MAIL_SEND_FAILED("Failed to send email", HttpStatus.NOT_IMPLEMENTED),
    OTP_SEND_FAILED("Failed to send OTP", HttpStatus.NOT_IMPLEMENTED),
    EXTERNAL_SERVICE_ERROR("External service failed: %s", HttpStatus.BAD_GATEWAY),

    // === 9. System & Uncategorized ===
    NOT_IMPLEMENTED("Feature not implemented", HttpStatus.NOT_IMPLEMENTED),
    DATABASE_ERROR("Database error", HttpStatus.NOT_IMPLEMENTED),
    UNCATEGORIZED_EXCEPTION("Unexpected error occurred", HttpStatus.NOT_IMPLEMENTED),
    GENERATE_TOKEN_EXCEPTION("Failed to generate token", HttpStatus.NOT_IMPLEMENTED);

    private final String message;
    private final HttpStatus httpStatus;

    ErrorCode(String message, HttpStatus httpStatus) {
        this.message = message;
        this.httpStatus = httpStatus;
    }

    public int getHttpStatusCode() {
        return httpStatus.value();
    }
}
