package tipone.buone.api.vehiclemanagement.common.constants;

public class MessageConstant {
    public static final String ERROR_NOT_FOUND_PREFIX_ENTITY = "Not found prefix entity";

    public static final String USERNAME_NOT_BLANK = "Username cannot be blank";
    public static final String USERNAME_SIZE = "Username must be between 3 to 50 characters";
    public static final String USERNAME_PATTERN = "Username can only contain letters, numbers and underscores";
    public static final String USERNAME_REGEX_PATTERN = "^[a-zA-Z0-9_]+$";

    public static final String PASSWORD_NOT_BLANK = "Password cannot be blank";
    public static final String PASSWORD_SIZE = "Password must be between 6 to 50 characters";
    public static final String PASSWORD_PATTERN = "Password must contain at least 1 lowercase letter, 1 uppercase letter and 1 number";
    public static final String PASSWORD_REGEX_PATTERN = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).*$";

    public static final String LOGIN_SUCCESS = "Login successful";
    public static final String REGISTER_SUCCESS = "Registration successful";
    public static final String LOGIN_FAILED = "Invalid user or password";
    public static final String USER_ALREADY_EXISTS = "Username already exists";
    public static final String USER_NOT_FOUND = "User not found";
    public static final String USER_FOUND_SUCCESS = "User found successfully";

    public static final String UNAUTHORIZED = "Missing or invalid token";
    public static final String FORBIDDEN = "You dont have permission to perform this action";
}
