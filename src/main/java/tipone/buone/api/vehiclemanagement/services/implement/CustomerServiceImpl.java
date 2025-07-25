package tipone.buone.api.vehiclemanagement.services.implement;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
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

@Slf4j
@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {
    private final CustomerRepository customerRepository;
    private final CountryService countryService;
    private final CustomerMapper customerMapper;

    @Override
    public void add(CustomerDTO customerDTO) {
        if (existsByFullName(customerDTO.getFullName()))
            throw new AppException(ErrorCode.RESOURCE_ALREADY_EXISTS, "Full name");
        if (existsByTaxNumber(customerDTO.getTaxNumber()))
            throw new AppException(ErrorCode.RESOURCE_ALREADY_EXISTS, "Tax number");
        if (existsByEmail(customerDTO.getEmail()))
            throw new AppException(ErrorCode.RESOURCE_ALREADY_EXISTS,"Email");
        if (existsByPhone(customerDTO.getPhone()))
            throw new AppException(ErrorCode.RESOURCE_ALREADY_EXISTS,"Phone");
        Country country = countryService.findByCodeAndDial(customerDTO.getCode(), customerDTO.getDial());
        Customer customer = customerMapper.mapCustomerDTOToEntity(customerDTO, country);
        customer.setActive(true);
        customerRepository.save(customer);
    }

    @Override
    public boolean existsByTaxNumber(String taxNumber) {
        return customerRepository.findByTaxNumber(taxNumber).isPresent();
    }

    @Override
    public boolean existsByFullName(String fullName) {
        return customerRepository.findByFullName(fullName).isPresent();
    }

    @Override
    public boolean existsByEmail(String email) {
        return customerRepository.findByEmail(email).isPresent();
    }

    @Override
    public boolean existsByPhone(String phone) {
        return customerRepository.findByPhone(phone).isPresent();
    }

    @Override
    public void deleteCustomer(String id) {
        Customer customer = customerRepository.findByIdAndIsActiveTrue(id)
                .orElseThrow(() -> new AppException(ErrorCode.RESOURCE_NOT_FOUND, "Customer"));
        customer.setActive(false);
        customerRepository.save(customer);
    }

    @Override
    public CustomerDTO getCustomerDetail(String id) {
        Customer customer = customerRepository.findByIdWithCountry(id)
                .orElseThrow(() -> new AppException(ErrorCode.RESOURCE_NOT_FOUND, "Customer"));
        return customerMapper.toDTO(customer);
    }
}