package tipone.buone.api.vehiclemanagement.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tipone.buone.api.vehiclemanagement.common.base.ApiResponse;
import tipone.buone.api.vehiclemanagement.common.constants.MessageConstant;
import tipone.buone.api.vehiclemanagement.models.dto.ForgotPasswordDTO;
import tipone.buone.api.vehiclemanagement.models.dto.OtpVerificationDTO;
import tipone.buone.api.vehiclemanagement.models.dto.UpdatePasswordDTO;
import tipone.buone.api.vehiclemanagement.services.AccountService;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AccountService accountService;
    @PostMapping("/forgot-password")
    public ApiResponse<?> forgotPassword(@RequestBody ForgotPasswordDTO forgotPasswordDTO){
        accountService.forgotPassword(forgotPasswordDTO);
        ApiResponse<?> apiResponse = new ApiResponse<>();
        apiResponse.setCode(200);
        apiResponse.setStatus("OK");
        apiResponse.setMessage(MessageConstant.RESEND_OTP_SUCCESS);
        return apiResponse;
    }

    @PostMapping("/verify-otp")
    public ApiResponse<?> verifyOtp(@RequestBody OtpVerificationDTO otpVerificationDTO){
        accountService.verifyOtp(otpVerificationDTO);
        ApiResponse<?> apiResponse = new ApiResponse<>();
        apiResponse.setCode(200);
        apiResponse.setStatus("OK");
        apiResponse.setMessage(MessageConstant.VERIFY_SUCCESS);
        return apiResponse;
    }

    @PostMapping("/reset-password")
    public ApiResponse<?> resetPassword(@RequestBody UpdatePasswordDTO updatePasswordDTO){
        accountService.updatePassword(updatePasswordDTO);
        ApiResponse<?> apiResponse = new ApiResponse<>();
        apiResponse.setCode(200);
        apiResponse.setStatus("OK");
        apiResponse.setMessage(MessageConstant.RESET_PASSWORD_SUCCESS);
        return apiResponse;
    }
}