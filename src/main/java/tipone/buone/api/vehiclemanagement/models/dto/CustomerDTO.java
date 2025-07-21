package tipone.buone.api.vehiclemanagement.models.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import tipone.buone.api.vehiclemanagement.validators.annotations.EmailConstraint;
import tipone.buone.api.vehiclemanagement.validators.annotations.NotBlankOrEmpty;
import tipone.buone.api.vehiclemanagement.validators.annotations.PhoneConstraint;
import tipone.buone.api.vehiclemanagement.validators.annotations.TaxNumberConstraint;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CustomerDTO {
    private String id;

    @NotBlankOrEmpty
    private String fullName;

    @EmailConstraint
    private String email;

    @PhoneConstraint
    private String phone;

    @TaxNumberConstraint
    private String taxNumber;

    @NotBlankOrEmpty
    private String address;

    private CountryDTO countryDTO;
}