package tipone.buone.api.vehiclemanagement.services;

import tipone.buone.api.vehiclemanagement.models.dto.ForgotPasswordDTO;
import tipone.buone.api.vehiclemanagement.models.dto.OtpVerificationDTO;
import tipone.buone.api.vehiclemanagement.models.dto.UpdatePasswordDTO;

public interface AccountService {
    void forgotPassword(ForgotPasswordDTO resendOtpDTO);
    void verifyOtp(OtpVerificationDTO otpVerificationDTO);
    void updatePassword(UpdatePasswordDTO updatePasswordDTO);
}