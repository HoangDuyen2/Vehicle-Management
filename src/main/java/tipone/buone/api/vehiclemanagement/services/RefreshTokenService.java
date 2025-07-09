package tipone.buone.api.vehiclemanagement.services;

import tipone.buone.api.vehiclemanagement.models.entities.Account;

public interface RefreshTokenService {
    String generateRefreshToken(Account account);
}
