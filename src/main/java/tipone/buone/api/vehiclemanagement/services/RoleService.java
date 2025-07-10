package tipone.buone.api.vehiclemanagement.services;

import tipone.buone.api.vehiclemanagement.enums.RoleType;
import tipone.buone.api.vehiclemanagement.models.entities.Role;

public interface RoleService {
    Role getUserRole(RoleType roleType);
}
