package tipone.buone.api.vehiclemanagement.services.implement;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tipone.buone.api.vehiclemanagement.enums.ErrorCode;
import tipone.buone.api.vehiclemanagement.exceptions.AppException;
import tipone.buone.api.vehiclemanagement.models.dto.LoginRequestDTO;
import tipone.buone.api.vehiclemanagement.models.dto.LoginResponseDTO;
import tipone.buone.api.vehiclemanagement.models.entities.Account;
import tipone.buone.api.vehiclemanagement.models.entities.RefreshToken;
import tipone.buone.api.vehiclemanagement.models.mappers.AccountMapper;
import tipone.buone.api.vehiclemanagement.repositories.AccountRepository;
import tipone.buone.api.vehiclemanagement.repositories.RefreshTokenRepository;
import tipone.buone.api.vehiclemanagement.repositories.RoleRepository;
import tipone.buone.api.vehiclemanagement.services.AuthService;
import tipone.buone.api.vehiclemanagement.services.JwtService;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthServiceImpl implements AuthService {

    private final AccountRepository accountRepository;
    private final RefreshTokenRepository refreshTokenRepository;
    private final RoleRepository roleRepository;
    private final JwtService jwtService;
    private final AccountMapper accountMapper;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public LoginResponseDTO login(LoginRequestDTO loginRequestDTO) {
        Account account = accountRepository.findByEmail(loginRequestDTO.getEmail())
                .orElseThrow(() -> new AppException(ErrorCode.INVALID_CREDENTIALS));
        if(!passwordEncoder.matches(loginRequestDTO.getPassword(), account.getPassword())){
            throw new AppException(ErrorCode.INVALID_CREDENTIALS);
        }
        if(!account.isActive()){
            throw new AppException(ErrorCode.ACCOUNT_LOCKED);
        }
        Set<String> rolesName = account.getRoles().stream()
                .map(role -> role.getName().name())
                .collect(Collectors.toSet());
        String accessToken = jwtService.generateToken(account.getId(), rolesName);
        String refreshToken = generateRefreshToken(account);
        return LoginResponseDTO.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .account(accountMapper.toDTO(account))
                .build();
    }

    @Override
    public String generateRefreshToken(Account account) {
        String newToken = UUID.randomUUID().toString();
        LocalDateTime newExpiry = LocalDateTime.now().plusDays(7);
        Optional<RefreshToken> oldRefreshToken = refreshTokenRepository.findByAccount(account);
        if(oldRefreshToken.isPresent()){
            RefreshToken rf = oldRefreshToken.get();
            rf.setRefreshToken(newToken);
            rf.setExpiredTime(newExpiry);
            rf.setUpdatedAt(LocalDateTime.now());
            rf.setRevokedAt(null);
            rf.setRevoked(false);
        } else {
            RefreshToken newRefreshToken = RefreshToken.builder()
                    .refreshToken(newToken)
                    .expiredTime(newExpiry)
                    .isRevoked(false)
                    .account(account)
                    .build();
            refreshTokenRepository.save(newRefreshToken);
        }
        return newToken;
    }
}
