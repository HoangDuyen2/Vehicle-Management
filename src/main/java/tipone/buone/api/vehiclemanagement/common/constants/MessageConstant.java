package tipone.buone.api.vehiclemanagement.common.constants;

public class MessageConstant {
    public static final String ERROR_NOT_FOUND_PREFIX_ENTITY = "Not found prefix entity";
    public static final String EMAIL_REGEX = "^[a-zA-Z0-9._]+@[a-zA-Z0-9.]+\\.[a-zA-Z]{2,}$";
    public static final String PASSWORD_REGEX = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)[A-Za-z\\d]{8,50}$";
    public static final String PHONE_REGEX = "^\\d{4,20}$";
    public static final String TAX_NUMBER_REGEX = "^(?!.*([ \\-])\\1)(?!.*(\\- )[0-9])(?!.*( \\-)[0-9])[0-9\\- ]{12,20}$\n";

    public static final String INVALID_EMAIL = "Email cannot be empty and must be valid.";
    public static final String INVALID_PASSWORD = "Password must be 8–50 chars with uppercase, lowercase and number.";
    public static final String INVALID_PHONE = "Phone number must contain only digits and be 4–20 characters long.";
    public static final String INVALID_TAX_NUMBER = "Tax number must be 12–20 characters long and can contain digits, spaces, and dashes.";
    public static final String REFRESH_TOKEN_NOT_FOUND = "Refresh token [{}] does not exist";
    public static final String REFRESH_TOKEN_IS_REVOKED = "Refresh token [{}] is revoked";
    public static final String REFRESH_TOKEN_IS_EXPIRED = "Refresh token [{}] is expired";

    public static final String LOGIN_SUCCESS = "Login successful";
    public static final String LOGOUT_SUCCESS = "Logout successful";
    public static final String REGISTER_SUCCESS = "Email verified successfully. Please check your email for the OTP.";
    public static final String VERIFY_REGISTRATION_SUCCESS = "Your account has been successfully registered.";
    public static final String USER_FOUND_SUCCESS = "User found successfully";
    public static final String RESEND_OTP_SUCCESS = "Verification code has been sent to your email.";
    public static final String VERIFY_SUCCESS = "OTP verified successfully.";
    public static final String RESET_PASSWORD_SUCCESS = "Password has been reset successfully.";
    public static final String TOKEN_REFRESH_SUCCESS = "Token refreshed successfully";
    public static final String CUSTOMER_FOUND_SUCCESS = "Customer fetched successfully";
}
