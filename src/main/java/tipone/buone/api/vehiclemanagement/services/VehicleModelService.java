package tipone.buone.api.vehiclemanagement.services;

import tipone.buone.api.vehiclemanagement.enums.VehicleType;
import tipone.buone.api.vehiclemanagement.models.dto.VehicleModelDTO;
import tipone.buone.api.vehiclemanagement.models.dto.VehicleModelUpdateDTO;
import tipone.buone.api.vehiclemanagement.models.entities.VehicleModel;

public interface VehicleModelService {
    void add(VehicleModelDTO vehicleModelDTO);
    void deleteVehicleModel(String id);
    VehicleModel findByIdAndIsActiveTrue(String vehicleModelId);
    void update(VehicleModelUpdateDTO vehicleModelUpdateDTO, String id);
    void duplicatedVehicleType(VehicleType vehicleType);
}