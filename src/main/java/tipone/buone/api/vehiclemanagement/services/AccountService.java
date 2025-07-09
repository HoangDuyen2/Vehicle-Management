package tipone.buone.api.vehiclemanagement.services;

import tipone.buone.api.vehiclemanagement.models.dto.auth.ForgotPasswordDTO;
import tipone.buone.api.vehiclemanagement.models.dto.auth.OtpVerificationDTO;
import tipone.buone.api.vehiclemanagement.models.dto.auth.RegisterDTO;
import tipone.buone.api.vehiclemanagement.models.dto.auth.UpdatePasswordDTO;
import tipone.buone.api.vehiclemanagement.models.entities.Account;

public interface AccountService {
    void forgotPassword(ForgotPasswordDTO resendOtpDTO);
    void verifyOtp(OtpVerificationDTO otpVerificationDTO);
    void updatePassword(UpdatePasswordDTO updatePasswordDTO);
    Account findByEmail(String email);
    void register(RegisterDTO registerDTO);
    void verifyRegistrationOtp(OtpVerificationDTO otpVerificationDTO);
}