package tipone.buone.api.vehiclemanagement.models.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import tipone.buone.api.vehiclemanagement.validators.annotations.EmailConstraint;
import tipone.buone.api.vehiclemanagement.validators.annotations.PasswordConstraint;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LoginRequestDTO {

    @EmailConstraint(message = "INVALID_CREDENTIALS")
    private String email;

    @PasswordConstraint(message = "INVALID_CREDENTIALS")
    private String password;
}