package tipone.buone.api.vehiclemanagement.models.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import tipone.buone.api.vehiclemanagement.validators.annotations.PasswordConstraint;
import tipone.buone.api.vehiclemanagement.validators.annotations.UsernameConstraint;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegisterDTO {

    @UsernameConstraint(message = "USERNAME_INVALID")
    private String username;

    @PasswordConstraint(message = "PASSWORD_INVALID")
    private String password;
}
