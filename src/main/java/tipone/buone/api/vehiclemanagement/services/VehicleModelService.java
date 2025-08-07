package tipone.buone.api.vehiclemanagement.services;

import tipone.buone.api.vehiclemanagement.models.dto.BaseSearchDTO;
import tipone.buone.api.vehiclemanagement.models.dto.VehicleModelDTO;
import tipone.buone.api.vehiclemanagement.models.dto.pagination.PageListDTO;
import tipone.buone.api.vehiclemanagement.models.entities.VehicleModel;

public interface VehicleModelService {
    void add(VehicleModelDTO vehicleModelDTO);
    void deleteVehicleModel(String id);
    VehicleModel findByIdAndIsActiveTrue(String vehicleModelId);
    PageListDTO<VehicleModelDTO> search(BaseSearchDTO<VehicleModelDTO> request);
}