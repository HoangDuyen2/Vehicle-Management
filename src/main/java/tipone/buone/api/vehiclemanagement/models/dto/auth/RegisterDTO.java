package tipone.buone.api.vehiclemanagement.models.dto.auth;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import tipone.buone.api.vehiclemanagement.common.constants.MessageConstant;
import tipone.buone.api.vehiclemanagement.validators.annotations.EmailConstraint;
import tipone.buone.api.vehiclemanagement.validators.annotations.PasswordConstraint;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RegisterDTO {
    @EmailConstraint(message = MessageConstant.INVALID_EMAIL)
    private String email;
    @PasswordConstraint(message = MessageConstant.INVALID_PASSWORD)
    private String password;
}