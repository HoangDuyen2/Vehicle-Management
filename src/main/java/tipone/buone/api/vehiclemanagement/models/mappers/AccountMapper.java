package tipone.buone.api.vehiclemanagement.models.mappers;

import org.mapstruct.Mapper;
import tipone.buone.api.vehiclemanagement.models.dto.AccountDTO;
import tipone.buone.api.vehiclemanagement.models.entities.Account;

@Mapper(componentModel = "spring", uses = RoleMapper.class)
public interface AccountMapper {
    AccountDTO toDTO(Account account);
}