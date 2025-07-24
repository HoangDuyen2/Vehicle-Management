package tipone.buone.api.vehiclemanagement.services.implement;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tipone.buone.api.vehiclemanagement.enums.ErrorCode;
import tipone.buone.api.vehiclemanagement.exceptions.AppException;
import tipone.buone.api.vehiclemanagement.models.dto.CustomerDTO;
import tipone.buone.api.vehiclemanagement.models.entities.Country;
import tipone.buone.api.vehiclemanagement.models.entities.Customer;
import tipone.buone.api.vehiclemanagement.models.mappers.CustomerMapper;
import tipone.buone.api.vehiclemanagement.repositories.CustomerRepository;
import tipone.buone.api.vehiclemanagement.services.CountryService;
import tipone.buone.api.vehiclemanagement.services.CustomerService;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {
    private final CustomerRepository customerRepository;
    private final CountryService countryService;
    private final CustomerMapper customerMapper;

    @Override
    public void add(CustomerDTO customerDTO) {
        existsByFullName(customerDTO.getFullName());
        existsByTaxNumber(customerDTO.getTaxNumber());
        existsByEmail(customerDTO.getEmail());
        existsByPhone(customerDTO.getPhone());
        Country country = countryService.findByCodeAndDial(customerDTO.getCode(), customerDTO.getDial());
        Customer customer = customerMapper.mapCustomerDTOToEntity(customerDTO, country);
        customer.setActive(true);
        customerRepository.save(customer);
    }

    @Override
    public boolean existsByTaxNumber(String taxNumber) {
        customerRepository.findByTaxNumber(taxNumber)
                .ifPresent(c -> {
                    throw new AppException(ErrorCode.RESOURCE_ALREADY_EXISTS, "Customer's tax number");
                });
        return false;
    }

    @Override
    public boolean existsByFullName(String fullName) {
        customerRepository.findByFullName(fullName)
                .ifPresent(c -> {
                    throw new AppException(ErrorCode.RESOURCE_ALREADY_EXISTS, "Customer's name ");
                });
        return false;
    }

    @Override
    public boolean existsByEmail(String email) {
        customerRepository.findByEmail(email)
                .ifPresent(c -> {
                    throw new AppException(ErrorCode.RESOURCE_ALREADY_EXISTS, "Customer's email");
                });
        return false;
    }

    @Override
    public boolean existsByPhone(String phone) {
        customerRepository.findByPhone(phone)
                .ifPresent(c -> {
                    throw new AppException(ErrorCode.RESOURCE_ALREADY_EXISTS, "Customer's phone");
                });
        return false;
    }
}