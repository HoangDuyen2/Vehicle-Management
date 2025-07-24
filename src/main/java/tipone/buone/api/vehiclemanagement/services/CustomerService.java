package tipone.buone.api.vehiclemanagement.services;

import tipone.buone.api.vehiclemanagement.models.dto.CustomerDTO;

public interface CustomerService {
    CustomerDTO getCustomerDetail(String id);
}