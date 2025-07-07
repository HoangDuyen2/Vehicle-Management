package tipone.buone.api.vehiclemanagement.services;

import tipone.buone.api.vehiclemanagement.models.dto.LoginRequestDTO;
import tipone.buone.api.vehiclemanagement.models.dto.LoginResponseDTO;
import tipone.buone.api.vehiclemanagement.models.entities.Account;

public interface AuthService {
    LoginResponseDTO login(LoginRequestDTO loginRequestDTO);
    String generateRefreshToken(Account account);
    String register(LoginRequestDTO loginRequestDTO);
}
