package tipone.buone.api.vehiclemanagement.services.implement;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import tipone.buone.api.vehiclemanagement.enums.ErrorCode;
import tipone.buone.api.vehiclemanagement.enums.VehicleType;
import tipone.buone.api.vehiclemanagement.exceptions.AppException;
import tipone.buone.api.vehiclemanagement.models.dto.VehicleModelDTO;
import tipone.buone.api.vehiclemanagement.models.dto.VehicleModelUpdateDTO;
import tipone.buone.api.vehiclemanagement.models.entities.Customer;
import tipone.buone.api.vehiclemanagement.models.entities.VehicleModel;
import tipone.buone.api.vehiclemanagement.models.mappers.VehicleModelMapper;
import tipone.buone.api.vehiclemanagement.repositories.VehicleModelRepository;
import tipone.buone.api.vehiclemanagement.services.CustomerService;
import tipone.buone.api.vehiclemanagement.services.VehicleModelService;

@Slf4j
@Service
@RequiredArgsConstructor
public class VehicleModelServiceImpl implements VehicleModelService {
    private final VehicleModelRepository vehicleModelRepository;
    private final CustomerService customerService;
    private final VehicleModelMapper vehicleModelMapper;

    @Override
    public void add(VehicleModelDTO vehicleModelDTO) {
        Customer customer = customerService.findByIdAndIsActiveTrue(vehicleModelDTO.getCustomerId());
        VehicleModel vehicleModel = vehicleModelMapper.mapVehicleModelDTOToEntity(vehicleModelDTO, customer);
        vehicleModel.setActive(true);
        vehicleModelRepository.save(vehicleModel);
    }

    @Override
    public void deleteVehicleModel(String id) {
        VehicleModel vehicleModel = findByIdAndIsActiveTrue(id);
        vehicleModel.setActive(false);
        vehicleModelRepository.save(vehicleModel);
    }

    @Override
    public VehicleModel findByIdAndIsActiveTrue(String vehicleModelId) {
        return vehicleModelRepository.findByIdAndIsActiveTrue(vehicleModelId)
                .orElseThrow(() -> new AppException(ErrorCode.RESOURCE_NOT_FOUND, "Vehicle model"));
    }

    @Override
    public void update(VehicleModelUpdateDTO vehicleModelUpdateDTO, String id){
        VehicleModel oldVehicleModel = findByIdAndIsActiveTrue(id);

        if (vehicleModelUpdateDTO.getType() != null){
            duplicatedVehicleType(vehicleModelUpdateDTO.getType());
            oldVehicleModel.setType(vehicleModelUpdateDTO.getType());
        }
        if (vehicleModelUpdateDTO.getCustomerId() != null){
            Customer customer = customerService.findByIdAndIsActiveTrue(vehicleModelUpdateDTO.getCustomerId());
            oldVehicleModel.setCustomer(customer);
        }
        if (vehicleModelUpdateDTO.getCode() != null)
            oldVehicleModel.setCode(vehicleModelUpdateDTO.getCode());
        if (vehicleModelUpdateDTO.getName() != null)
            oldVehicleModel.setName(vehicleModelUpdateDTO.getName());

        vehicleModelRepository.save(oldVehicleModel);
    }

    @Override
    public void duplicatedVehicleType(VehicleType vehicleType) {
        try {
            VehicleType.valueOf(vehicleType.name());
        }catch (IllegalArgumentException | NullPointerException e){
            throw new AppException(ErrorCode.VALIDATION_ERROR);
        }
    }
}