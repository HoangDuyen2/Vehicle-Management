package tipone.buone.api.vehiclemanagement.services;

import tipone.buone.api.vehiclemanagement.models.entities.VehicleModel;

public interface VehicleModelService {
    void deleteVehicleModel(String id);
    VehicleModel findByIdAndIsActiveTrue(String vehicleModelId);
}