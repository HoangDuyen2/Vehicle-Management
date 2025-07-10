package tipone.buone.api.vehiclemanagement.services.implement;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import tipone.buone.api.vehiclemanagement.enums.CacheDuration;
import tipone.buone.api.vehiclemanagement.enums.ErrorCode;
import tipone.buone.api.vehiclemanagement.enums.RoleType;
import tipone.buone.api.vehiclemanagement.exceptions.AppException;
import tipone.buone.api.vehiclemanagement.models.dto.auth.*;
import tipone.buone.api.vehiclemanagement.models.entities.Account;
import tipone.buone.api.vehiclemanagement.models.entities.Role;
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
    private final RoleService roleService;
    private final CacheService cacheService;

    @Override
    public void forgotPassword(ForgotPasswordDTO forgotPasswordDTO) {
        String email = forgotPasswordDTO.getEmail();
//        Account account = findByEmail(forgotPasswordDTO.getEmail());
        if (!otpService.isOtpLimitExceeded(email)){
            throw new AppException(ErrorCode.OTP_LIMIT_EXCEEDED, "Resend");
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
    public AuthenticationDTO login(LoginDTO loginRequestDTO) {
        Account account = accountRepository.findByEmail(loginRequestDTO.getEmail())
                .orElseThrow(() -> new AppException(ErrorCode.INVALID_CREDENTIALS));
        if(!passwordService.matches(loginRequestDTO.getPassword(), account.getPassword())){
            throw new AppException(ErrorCode.INVALID_CREDENTIALS);
        }
        if(!account.isActive()){
            throw new AppException(ErrorCode.ACCOUNT_LOCKED);
        }
        Set<String> roleNames = account.getRoles().stream()
                .map(role -> role.getName().name())
                .collect(Collectors.toSet());
        String accessToken = jwtService.generateToken(account.getId(), roleNames);
        String refreshToken = refreshTokenService.generateRefreshToken(account);
        return AuthenticationDTO.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .account(accountMapper.toDTO(account))
                .build();
    }

    @Override
    public void register(RegisterDTO registerDTO) {
        String email = registerDTO.getEmail();
        if (!otpService.isOtpLimitExceeded(email)) {
            throw new AppException(ErrorCode.OTP_LIMIT_EXCEEDED, "send");
        }
        Integer requestCount = cacheService.fetch(
                CacheDuration.CACHE_RESEND_OTP_REQUEST.getCacheName(),
                email,
                Integer.class
        );
        if (requestCount != null) {
            RegisterDTO cachedRegistration = cacheService.fetch(
                    CacheDuration.CACHE_REGISTRATION.getCacheName(),
                    email,
                    RegisterDTO.class
            );
            if (cachedRegistration == null) {
                otpService.deleteOtp(email, CacheDuration.CACHE_OTP.getCacheName());
                otpService.deleteOtp(email, CacheDuration.CACHE_RESEND_OTP_REQUEST.getCacheName());
                throw new AppException(ErrorCode.REGISTRATION_EXPIRED);
            }
            emailService.sendOtpByEmail(email);
            otpService.increaseRequestCount(email);
            return;
        }
        if (accountRepository.existsByEmail(email)) {
            throw new AppException(ErrorCode.RESOURCE_ALREADY_EXISTS, "Email");
        }
        String hashedPassword = passwordService.encryptPassword(registerDTO.getPassword());
        RegisterDTO cachedRegistration = new RegisterDTO();
        cachedRegistration.setEmail(email);
        cachedRegistration.setPassword(hashedPassword);
        cacheService.put(CacheDuration.CACHE_REGISTRATION.getCacheName(), email, cachedRegistration);
        emailService.sendOtpByEmail(email);
        otpService.increaseRequestCount(email);
    }

    @Override
    public void verifyRegistrationByOtp(OtpVerificationDTO otpVerificationDTO) {
        RegisterDTO cachedRegistration = cacheService.fetch(
                CacheDuration.CACHE_REGISTRATION.getCacheName(),
                otpVerificationDTO.getEmail(),
                RegisterDTO.class
        );
        if (cachedRegistration == null) {
            otpService.deleteOtp(otpVerificationDTO.getEmail(), CacheDuration.CACHE_OTP.getCacheName());
            throw new AppException(ErrorCode.INVALID_OTP, "Register's");
        }
        String cachedOtp = otpService.getOtp(otpVerificationDTO.getEmail());
        if (cachedOtp == null || !otpService.verifyOtp(otpVerificationDTO.getOtp(), cachedOtp)) {
            throw new AppException(ErrorCode.INVALID_OTP, "Register's");
        }
        Role userRole = roleService.getUserRole(RoleType.USER);
        Account account = accountMapper.mapRegisterDtoToEntity(cachedRegistration, userRole);
        accountRepository.save(account);
        cacheService.delete(CacheDuration.CACHE_REGISTRATION.getCacheName(), otpVerificationDTO.getEmail());
        otpService.deleteOtp(otpVerificationDTO.getEmail(), CacheDuration.CACHE_OTP.getCacheName());
    }


}