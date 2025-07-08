package tipone.buone.api.vehiclemanagement.services.implement;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tipone.buone.api.vehiclemanagement.enums.ErrorCode;
import tipone.buone.api.vehiclemanagement.exceptions.AppException;
import tipone.buone.api.vehiclemanagement.models.dto.ForgotPasswordDTO;
import tipone.buone.api.vehiclemanagement.models.dto.OtpVerificationDTO;
import tipone.buone.api.vehiclemanagement.models.dto.UpdatePasswordDTO;
import tipone.buone.api.vehiclemanagement.models.entities.Account;
import tipone.buone.api.vehiclemanagement.repositories.AccountRepository;
import tipone.buone.api.vehiclemanagement.services.AccountService;
import tipone.buone.api.vehiclemanagement.services.EmailService;
import tipone.buone.api.vehiclemanagement.services.OtpService;
import tipone.buone.api.vehiclemanagement.services.PasswordService;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {
    private final EmailService emailService;
    private final OtpService otpService;
    private final PasswordService passwordService;
    private final AccountRepository accountRepository;
    @Override
    public void forgotPassword(ForgotPasswordDTO forgotPasswordDTO) {
        String email = forgotPasswordDTO.getEmail();
        if (otpService.checkDailyOTPRequestCount(email)){
            otpService.increaseRequestCount(email);
            emailService.sendOtpByEmail(email);
        }
        else throw new AppException(ErrorCode.OTP_LIMIT_EXCEEDED);
    }

    @Override
    public void verifyOtp(OtpVerificationDTO otpVerificationDTO) {
        String cachedOtp = otpService.getOtp(otpVerificationDTO.getEmail());
        if (cachedOtp != null&&otpService.verifyOtp(otpVerificationDTO.getOtp(), cachedOtp)){
            otpService.deleteOtpInCache(otpVerificationDTO.getEmail(),"cacheOtp");
        }
        else throw new AppException(ErrorCode.INVALID_OTP);
    }

    @Override
    public void updatePassword(UpdatePasswordDTO updatePasswordDTO) {
        Account account = accountRepository.findByEmail(updatePasswordDTO.getEmail()).orElse(null);
        if (account == null)
            throw new AppException(ErrorCode.RESOURCE_NOT_FOUND, "Account");
        String password = passwordService.encryptPassword(updatePasswordDTO.getNewPassword());
        account.setPassword(password);
        accountRepository.save(account);
    }
}