package tipone.buone.api.vehiclemanagement.services;

import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;

public interface JwtService {
    String generateToken(String id, String role);
    String getToken(HttpServletRequest request);
    Claims extractClaims(String token);
    boolean validateToken(String token);
    String extractId(String token);
    String extractRole(String token);
}
