package tipone.buone.api.vehiclemanagement.models.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import static tipone.buone.api.vehiclemanagement.common.constants.MessageConstant.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginDTO {
    
    @NotBlank(message = USERNAME_NOT_BLANK)
    @Size(min = 3, max = 50, message = USERNAME_SIZE)
    @Pattern(regexp = USERNAME_REGEX_PATTERN, message = USERNAME_PATTERN)
    private String username;

    @NotBlank(message = PASSWORD_NOT_BLANK)
    @Size(min = 6, max = 50, message = PASSWORD_SIZE)
    @Pattern(regexp = PASSWORD_REGEX_PATTERN, message = PASSWORD_PATTERN)
    private String password;
}