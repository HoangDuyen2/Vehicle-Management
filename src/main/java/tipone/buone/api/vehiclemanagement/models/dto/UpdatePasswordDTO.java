package tipone.buone.api.vehiclemanagement.models.dto;

import lombok.Data;
import lombok.RequiredArgsConstructor;
import tipone.buone.api.vehiclemanagement.validators.annotations.EmailConstraint;
import tipone.buone.api.vehiclemanagement.validators.annotations.PasswordConstraint;

@Data
@RequiredArgsConstructor
public class UpdatePasswordDTO {
    @PasswordConstraint
    private String newPassword;
    private String email;
}