package tipone.buone.api.vehiclemanagement.models.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import tipone.buone.api.vehiclemanagement.validators.annotations.EmailConstraint;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ForgotPasswordDTO {
    private String email;
}