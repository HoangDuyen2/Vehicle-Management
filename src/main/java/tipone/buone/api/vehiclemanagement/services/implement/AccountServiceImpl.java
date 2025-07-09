package tipone.buone.api.vehiclemanagement.services.implement;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import tipone.buone.api.vehiclemanagement.enums.CacheDuration;
import tipone.buone.api.vehiclemanagement.enums.ErrorCode;
import tipone.buone.api.vehiclemanagement.enums.RoleType;
import tipone.buone.api.vehiclemanagement.exceptions.AppException;
import tipone.buone.api.vehiclemanagement.models.dto.auth.ForgotPasswordDTO;
import tipone.buone.api.vehiclemanagement.models.dto.auth.OtpVerificationDTO;
import tipone.buone.api.vehiclemanagement.models.dto.auth.RegisterDTO;
import tipone.buone.api.vehiclemanagement.models.dto.auth.UpdatePasswordDTO;
import tipone.buone.api.vehiclemanagement.models.entities.Account;
import tipone.buone.api.vehiclemanagement.models.entities.Role;

import java.util.Set;
import tipone.buone.api.vehiclemanagement.models.mappers.AccountMapper;
import tipone.buone.api.vehiclemanagement.repositories.AccountRepository;
import tipone.buone.api.vehiclemanagement.repositories.RoleRepository;
import tipone.buone.api.vehiclemanagement.services.AccountService;
import tipone.buone.api.vehiclemanagement.services.CacheService;
import tipone.buone.api.vehiclemanagement.services.EmailService;
import tipone.buone.api.vehiclemanagement.services.OtpService;
import tipone.buone.api.vehiclemanagement.services.PasswordService;

@Slf4j
@Service
@RequiredArgsConstructor
public class  AccountServiceImpl implements AccountService {
    private final EmailService emailService;
    private final OtpService otpService;
    private final PasswordService passwordService;
    private final AccountRepository accountRepository;
    private final RoleRepository roleRepository;
    private final AccountMapper accountMapper;
    private final CacheService cacheService;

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
    public void register(RegisterDTO registerDTO) {
        if (accountRepository.existsByEmail(registerDTO.getEmail())) {
            throw new AppException(ErrorCode.RESOURCE_ALREADY_EXISTS, (Object) "Email");
        }
        String hashedPassword = passwordService.encryptPassword(registerDTO.getPassword());
        RegisterDTO cachedRegistration = new RegisterDTO();
        cachedRegistration.setEmail(registerDTO.getEmail());
        cachedRegistration.setPassword(hashedPassword);
        cacheService.put(CacheDuration.CACHE_REGISTRATION.getCacheName(), registerDTO.getEmail(), cachedRegistration);
        String otp = otpService.generateOtp(registerDTO.getEmail());
        emailService.sendOtpByEmail(registerDTO.getEmail());
    }

    @Override
    public void verifyRegistrationOtp(OtpVerificationDTO otpVerificationDTO) {
        RegisterDTO cachedRegistration = cacheService.fetch(
                CacheDuration.CACHE_REGISTRATION.getCacheName(),
                otpVerificationDTO.getEmail(),
                RegisterDTO.class
        );
        String cachedOtp = otpService.getOtp(otpVerificationDTO.getEmail());
        if (cachedOtp == null || !otpService.verifyOtp(otpVerificationDTO.getOtp(), cachedOtp)) {
            throw new AppException(ErrorCode.INVALID_OTP, "Register's OTP is invalid");
        }
        Role userRole = roleRepository.findByName(RoleType.USER).orElse(null);
        Account account = accountMapper.toAccountEntity(cachedRegistration, userRole);
        accountRepository.save(account);
        cacheService.delete(CacheDuration.CACHE_REGISTRATION.getCacheName(), otpVerificationDTO.getEmail());
        otpService.deleteOtp(otpVerificationDTO.getEmail(), CacheDuration.CACHE_OTP.getCacheName());
    }
}