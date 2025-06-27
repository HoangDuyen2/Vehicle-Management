package tipone.buone.api.vehiclemanagement.models.mappers;

import org.mapstruct.Mapper;
import tipone.buone.api.vehiclemanagement.models.dto.UserDTO;
import tipone.buone.api.vehiclemanagement.models.entities.User;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserDTO toDTO(User user);
}