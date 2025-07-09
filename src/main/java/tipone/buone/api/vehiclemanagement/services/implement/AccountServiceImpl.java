package tipone.buone.api.vehiclemanagement.services.implement;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tipone.buone.api.vehiclemanagement.enums.CacheDuration;
import tipone.buone.api.vehiclemanagement.enums.ErrorCode;
import tipone.buone.api.vehiclemanagement.exceptions.AppException;
import tipone.buone.api.vehiclemanagement.models.dto.auth.*;
import tipone.buone.api.vehiclemanagement.models.entities.Account;
import tipone.buone.api.vehiclemanagement.models.mappers.AccountMapper;
import tipone.buone.api.vehiclemanagement.repositories.AccountRepository;
import tipone.buone.api.vehiclemanagement.services.*;

import java.util.Set;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class  AccountServiceImpl implements AccountService {
    private final EmailService emailService;
    private final OtpService otpService;
    private final PasswordService passwordService;
    private final AccountRepository accountRepository;
    private final JwtService jwtService;
    private final RefreshTokenService refreshTokenService;
    private final AccountMapper accountMapper;

    @Override
    public void forgotPassword(ForgotPasswordDTO forgotPasswordDTO) {
        String email = forgotPasswordDTO.getEmail();
//        Account account = findByEmail(forgotPasswordDTO.getEmail());
        if (!otpService.isOtpLimitExceeded(email)){
            throw new AppException(ErrorCode.OTP_LIMIT_EXCEEDED);
        }
        otpService.increaseRequestCount(email);
        emailService.sendOtpByEmail(email);
    }

    @Override
    public void verifyOtp(OtpVerificationDTO otpVerificationDTO) {
        String cachedOtp = otpService.getOtp(otpVerificationDTO.getEmail());
        if (cachedOtp != null && otpService.verifyOtp(otpVerificationDTO.getOtp(), cachedOtp)){
            otpService.deleteOtp(otpVerificationDTO.getEmail(), CacheDuration.CACHE_OTP.getCacheName());
        }
        else throw new AppException(ErrorCode.INVALID_OTP);
    }

    @Override
    public void updatePassword(UpdatePasswordDTO updatePasswordDTO) {
        Account account = findByEmail(updatePasswordDTO.getEmail());
        String password = passwordService.encryptPassword(updatePasswordDTO.getNewPassword());
        account.setPassword(password);
        accountRepository.save(account);
    }

    @Override
    public Account findByEmail(String email) {
        return accountRepository.findByEmail(email).orElseThrow(() -> new AppException(ErrorCode.RESOURCE_NOT_FOUND,"Account"));
    }

    @Override
    @Transactional
    public AuthenticationDTO login(LoginDTO loginRequestDTO) {
        Account account = accountRepository.findByEmail(loginRequestDTO.getEmail())
                .orElseThrow(() -> new AppException(ErrorCode.INVALID_CREDENTIALS));
        if(!passwordService.matches(loginRequestDTO.getPassword(), account.getPassword())){
            throw new AppException(ErrorCode.INVALID_CREDENTIALS);
        }
        if(!account.isActive()){
            throw new AppException(ErrorCode.ACCOUNT_LOCKED);
        }
        Set<String> rolesName = account.getRoles().stream()
                .map(role -> role.getName().name())
                .collect(Collectors.toSet());
        String accessToken = jwtService.generateToken(account.getId(), rolesName);
        String refreshToken = refreshTokenService.generateRefreshToken(account);
        return AuthenticationDTO.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .account(accountMapper.toDTO(account))
                .build();
    }
}