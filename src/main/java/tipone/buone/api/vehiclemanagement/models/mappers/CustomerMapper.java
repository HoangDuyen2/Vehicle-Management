package tipone.buone.api.vehiclemanagement.models.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tipone.buone.api.vehiclemanagement.models.dto.CustomerDTO;
import tipone.buone.api.vehiclemanagement.models.entities.Country;
import tipone.buone.api.vehiclemanagement.models.entities.Customer;

@Mapper(componentModel = "spring")
public interface CustomerMapper {
    @Mapping(source = "country.dial", target = "dial")
    @Mapping(source = "country.code", target = "code")
    CustomerDTO toDTO(Customer customer);

    default Customer mapCustomerDTOToEntity(CustomerDTO customerDTO, Country country){
        Customer customer = Customer.builder()
                .fullName(customerDTO.getFullName())
                .phone(customerDTO.getPhone())
                .email(customerDTO.getEmail())
                .address(customerDTO.getAddress())
                .taxNumber(customerDTO.getTaxNumber())
                .build();
        if (country != null)
            customer.setCountry(country);
        return customer;
    }
}