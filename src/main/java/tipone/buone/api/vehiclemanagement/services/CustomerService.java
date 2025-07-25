package tipone.buone.api.vehiclemanagement.services;

import tipone.buone.api.vehiclemanagement.models.dto.CustomerDTO;

public interface CustomerService {
    void add(CustomerDTO customerDTO);
    boolean existsByTaxNumber(String taxNumber);
    boolean existsByFullName(String fullName);
    boolean existsByEmail(String email);
    boolean existsByPhone(String phone);
    void deleteCustomer(String id);
    CustomerDTO getCustomerDetail(String id);
}