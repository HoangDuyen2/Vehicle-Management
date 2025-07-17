package tipone.buone.api.vehiclemanagement.common.constants;

public class MessageConstant {
    public static final String ERROR_NOT_FOUND_PREFIX_ENTITY = "Not found prefix entity";
    public static final String EMAIL_REGEX = "^[a-zA-Z0-9._]+@[a-zA-Z0-9.]+\\.[a-zA-Z]{2,}$";
    public static final String PASSWORD_REGEX = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)[A-Za-z\\d]{8,50}$";

    public static final String INVALID_EMAIL = "Email cannot be empty and must be valid.";
    public static final String INVALID_PASSWORD = "Password must be 8–50 chars with uppercase, lowercase and number.";

    public static final String LOGIN_SUCCESS = "Login successful";
    public static final String REGISTER_SUCCESS = "Email verified successfully. Please check your email for the OTP.";
    public static final String VERIFY_REGISTRATION_SUCCESS = "Your account has been successfully registered.";
    public static final String USER_FOUND_SUCCESS = "User found successfully";
    public static final String RESEND_OTP_SUCCESS = "Verification code has been sent to your email.";
    public static final String VERIFY_SUCCESS = "OTP verified successfully.";
    public static final String RESET_PASSWORD_SUCCESS = "Password has been reset successfully.";

    public static final String TOKEN_REFRESH_SUCCESS = "Token refreshed successfully";
}
