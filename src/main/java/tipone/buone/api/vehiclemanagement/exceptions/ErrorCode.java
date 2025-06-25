package tipone.buone.api.vehiclemanagement.exceptions;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public enum ErrorCode {

    // 1xxx - Authentication & Authorization
    UNAUTHENTICATED(1001, "Unauthenticated", HttpStatus.UNAUTHORIZED),
    UNAUTHORIZED(1002, "You do not have permission", HttpStatus.FORBIDDEN),
    INVALID_CREDENTIALS(1003, "Username or password is incorrect", HttpStatus.UNAUTHORIZED),
    ACCOUNT_LOCKED(1004, "Your account is locked", HttpStatus.UNAUTHORIZED),
    UNVERIFIED_ACCOUNT(1005, "Account is not verified", HttpStatus.UNAUTHORIZED),

    // 2xxx - Validation
    VALIDATION_FAILED(2000, "Validation failed", HttpStatus.BAD_REQUEST),
    INVALID_NAME(2001, "Full name must not be empty", HttpStatus.BAD_REQUEST),
    PHONE_BLANK(2002, "Phone number must not be blank", HttpStatus.BAD_REQUEST),
    PHONE_INVALID_FORMAT(2003, "Phone number format is invalid", HttpStatus.BAD_REQUEST),
    EMAIL_BLANK(2004, "Email must not be blank", HttpStatus.BAD_REQUEST),
    EMAIL_INVALID_FORMAT(2005, "Email format is invalid", HttpStatus.BAD_REQUEST),
    ADDRESS_BLANK(2006, "Address must not be blank", HttpStatus.BAD_REQUEST),
    USERNAME_TOO_SHORT(2007, "Username must be at least {min} characters", HttpStatus.BAD_REQUEST),
    USERNAME_INVALID(2008, "Username must not be blank or has invalid format", HttpStatus.BAD_REQUEST),
    PASSWORD_INVALID(2009, "Password must not be blank or has invalid format", HttpStatus.BAD_REQUEST),
    PASSWORD_TOO_SHORT(2010, "Password must be at least {min} characters", HttpStatus.BAD_REQUEST),
    INVALID_OTP(2011, "OTP is invalid", HttpStatus.BAD_REQUEST),
    VALUE_REQUIRED(2012, "Required value is missing", HttpStatus.BAD_REQUEST),
    INVALID_DATE_FORMAT(2013, "Date format is invalid. Expected yyyy-MM-dd", HttpStatus.BAD_REQUEST),
    INVALID_PARAM(2014, "%s is invalid", HttpStatus.BAD_REQUEST),
    INVALID_JSON_FORMAT(2015, "Malformed JSON data", HttpStatus.BAD_REQUEST),
    INVALID_FIELD_FORMAT(2016, "Field %s has invalid format", HttpStatus.BAD_REQUEST),

    // 3xxx - Business Logic
    OPERATION_NOT_ALLOWED(3001, "Operation is not allowed", HttpStatus.BAD_REQUEST),
    INSUFFICIENT_STOCK(3002, "Insufficient stock for product %s", HttpStatus.CONFLICT),
    ACCOUNT_HAS_ORDERS(3003, "Account has orders and cannot be deleted", HttpStatus.CONFLICT),
    CATEGORY_HAS_PRODUCTS(3004, "Please delete related products before deleting the category", HttpStatus.CONFLICT),
    BRAND_HAS_PRODUCTS(3005, "Please delete related products before deleting the brand", HttpStatus.CONFLICT),

    // 4xxx - Resource / Data
    USER_NOT_FOUND(4001, "User not found", HttpStatus.NOT_FOUND),
    RESOURCE_NOT_FOUND(4002, "Resource not found", HttpStatus.NOT_FOUND),
    USER_ALREADY_EXISTS(4003, "User already exists", HttpStatus.CONFLICT),
    RESOURCE_ALREADY_EXISTS(4004, "Resource already exists", HttpStatus.CONFLICT),
    ROLE_NOT_FOUND(4005, "Role not found", HttpStatus.NOT_FOUND),
    DUPLICATE_KEY(4006, "Duplicate key constraint", HttpStatus.CONFLICT),
    PRODUCT_NOT_FOUND(4007, "Product not found", HttpStatus.NOT_FOUND),
    CATEGORY_NOT_FOUND(4008, "Category not found", HttpStatus.NOT_FOUND),
    BRAND_NOT_FOUND(4009, "Brand not found", HttpStatus.NOT_FOUND),
    ORDER_NOT_FOUND(4010, "Order not found", HttpStatus.NOT_FOUND),
    COLOR_NOT_FOUND(4011, "Color %s not found", HttpStatus.NOT_FOUND),
    PRODUCT_COLOR_NOT_FOUND(4012, "Product %s does not have color %s", HttpStatus.NOT_FOUND),
    CART_NOT_FOUND(4013, "Cart not found", HttpStatus.NOT_FOUND),
    CART_EMPTY(4014, "No products in cart", HttpStatus.NOT_FOUND),
    INVALID_REVIEW(4015, "Review does not exist", HttpStatus.NOT_FOUND),

    // 5xxx - Upload / External services
    UPLOAD_FAILED(5001, "Failed to upload file", HttpStatus.INTERNAL_SERVER_ERROR),
    CLOUDINARY_ERROR(5002, "Cloudinary service error", HttpStatus.BAD_GATEWAY),
    MAIL_SEND_FAILED(5003, "Failed to send email", HttpStatus.INTERNAL_SERVER_ERROR),
    PAYMENT_GATEWAY_ERROR(5004, "Payment service failed", HttpStatus.BAD_GATEWAY),
    OTP_SEND_FAILED(5005, "Failed to send OTP", HttpStatus.INTERNAL_SERVER_ERROR),
    EMAIL_NOT_FOUND_FROM_SERVER(5006, "Google could not find the email", HttpStatus.NOT_FOUND),

    // 9xxx - System & Uncategorized
    NOT_IMPLEMENTED(9001, "Feature not implemented", HttpStatus.NOT_IMPLEMENTED),
    DATABASE_ERROR(9002, "Database error", HttpStatus.INTERNAL_SERVER_ERROR),
    UNCATEGORIZED_EXCEPTION(9999, "Unexpected error occurred", HttpStatus.INTERNAL_SERVER_ERROR);

    private final int code;
    private final String message;
    private final HttpStatus httpStatus;

    ErrorCode(int code, String message, HttpStatus httpStatus) {
        this.code = code;
        this.message = message;
        this.httpStatus = httpStatus;
    }

    public int getHttpStatusCode() {
        return httpStatus.value();
    }
}
