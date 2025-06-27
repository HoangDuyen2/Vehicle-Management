package tipone.buone.api.vehiclemanagement.services;

import tipone.buone.api.vehiclemanagement.models.dto.LoginDTO;
import tipone.buone.api.vehiclemanagement.models.dto.UserDTO;
import tipone.buone.api.vehiclemanagement.models.entities.User;

public interface UserService {
    UserDTO login(LoginDTO loginDTO);
    UserDTO register(LoginDTO loginDTO);
    User findById(String id);
    UserDTO getUserById(String id);
}
