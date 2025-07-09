package tipone.buone.api.vehiclemanagement.models.mappers;

import org.mapstruct.Mapper;
import tipone.buone.api.vehiclemanagement.models.dto.auth.RegisterDTO;
import tipone.buone.api.vehiclemanagement.models.entities.Account;
import tipone.buone.api.vehiclemanagement.models.entities.Role;

import java.util.Set;

@Mapper(componentModel = "spring")
public interface AccountMapper {

    default Account toAccountEntity(RegisterDTO registerDTO, Role role) {
        Account account = new Account();
        account.setEmail(registerDTO.getEmail());
        account.setPassword(registerDTO.getPassword());
        account.setActive(true);
        if (role != null) {
            account.setRoles(Set.of(role));
        }
        return account;
    }
}