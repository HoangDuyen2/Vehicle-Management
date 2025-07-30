package tipone.buone.api.vehiclemanagement.services;

import tipone.buone.api.vehiclemanagement.models.dto.BaseSearchDTO;
import tipone.buone.api.vehiclemanagement.models.dto.CustomerDTO;
import tipone.buone.api.vehiclemanagement.models.dto.pagination.PageListResponse;
import tipone.buone.api.vehiclemanagement.models.dto.CustomerUpdateDTO;
import tipone.buone.api.vehiclemanagement.models.entities.Customer;
import tipone.buone.api.vehiclemanagement.models.dto.CustomerListDTO;
import tipone.buone.api.vehiclemanagement.models.dto.CustomerSearchDTO;
import tipone.buone.api.vehiclemanagement.models.dto.PageResponse;

public interface CustomerService {
    void add(CustomerDTO customerDTO);
    boolean existsByEmail(String email);
    boolean existsByPhone(String phone);
    void deleteCustomer(String id);
    CustomerDTO getCustomerDetail(String id);
    void update(String customerId, CustomerUpdateDTO customerUpdateDTO);
    Customer findByIdAndIsActiveTrue(String customerId);
    CustomerListDTO search(CustomerSearchDTO request);
    PageListResponse<CustomerDTO> search(BaseSearchDTO<CustomerDTO> request);
}