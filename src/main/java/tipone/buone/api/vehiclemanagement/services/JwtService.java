package tipone.buone.api.vehiclemanagement.services;

import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;

import java.util.Set;

public interface JwtService {
    String generateToken(String id, Set<String> roles);
    String getToken(HttpServletRequest request);
    Claims extractClaims(String token);
    boolean validateToken(String token);
    String extractId(String token);
    Set<String> extractRoles(String token);
}
