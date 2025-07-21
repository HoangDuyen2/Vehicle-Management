package tipone.buone.api.vehiclemanagement.models.mappers;

import org.mapstruct.Mapper;
import tipone.buone.api.vehiclemanagement.models.dto.CountryDTO;
import tipone.buone.api.vehiclemanagement.models.entities.Country;

@Mapper(componentModel = "spring")
public interface CountryMapper {
    default CountryDTO toDTO(Country country){
        CountryDTO countryDTO = new CountryDTO();
        countryDTO.setCode(country.getCode());
        countryDTO.setDial(country.getDial());
        return countryDTO;
    }
}