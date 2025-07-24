package tipone.buone.api.vehiclemanagement.services;

import tipone.buone.api.vehiclemanagement.models.dto.CustomerDTO;

public interface CustomerService {
    void add(CustomerDTO customerDTO);
    void existsByTaxNumber(String taxNumber);
    void existsByFullName(String fullName);
    void existsByEmail(String email);
    void existsByPhone(String phone);
}