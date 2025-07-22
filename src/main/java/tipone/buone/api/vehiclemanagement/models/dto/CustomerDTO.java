package tipone.buone.api.vehiclemanagement.models.dto;

import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import tipone.buone.api.vehiclemanagement.common.constants.MessageConstant;
import tipone.buone.api.vehiclemanagement.validators.annotations.NotBlankOrEmpty;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CustomerDTO {
    private String id;

    @NotBlankOrEmpty
    private String fullName;

    @Pattern(regexp = MessageConstant.EMAIL_REGEX, message = MessageConstant.INVALID_EMAIL)
    private String email;

    @Pattern(regexp = MessageConstant.PHONE_REGEX, message = MessageConstant.INVALID_PHONE)
    private String phone;

    @Pattern(regexp = MessageConstant.TAX_NUMBER_REGEX, message = MessageConstant.INVALID_TAX_NUMBER)
    private String taxNumber;

    @NotBlankOrEmpty
    private String address;

    @NotBlankOrEmpty
    private String dial;

    @NotBlankOrEmpty
    private String code;
}