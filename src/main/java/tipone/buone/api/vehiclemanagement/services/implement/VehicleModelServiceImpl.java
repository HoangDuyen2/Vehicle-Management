package tipone.buone.api.vehiclemanagement.services.implement;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import tipone.buone.api.vehiclemanagement.enums.ErrorCode;
import tipone.buone.api.vehiclemanagement.exceptions.AppException;
import tipone.buone.api.vehiclemanagement.models.entities.VehicleModel;
import tipone.buone.api.vehiclemanagement.repositories.VehicleModelRepository;
import tipone.buone.api.vehiclemanagement.services.VehicleModelService;

@Slf4j
@Service
@RequiredArgsConstructor
public class VehicleModelServiceImpl implements VehicleModelService {
    private final VehicleModelRepository vehicleModelRepository;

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
}