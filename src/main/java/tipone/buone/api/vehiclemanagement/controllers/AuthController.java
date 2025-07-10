package tipone.buone.api.vehiclemanagement.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tipone.buone.api.vehiclemanagement.common.base.ApiResponse;
import tipone.buone.api.vehiclemanagement.common.constants.MessageConstant;
import tipone.buone.api.vehiclemanagement.models.dto.auth.ForgotPasswordDTO;
import tipone.buone.api.vehiclemanagement.models.dto.auth.OtpVerificationDTO;
import tipone.buone.api.vehiclemanagement.models.dto.auth.RegisterDTO;
import tipone.buone.api.vehiclemanagement.models.dto.auth.UpdatePasswordDTO;
import tipone.buone.api.vehiclemanagement.models.dto.auth.LoginDTO;
import tipone.buone.api.vehiclemanagement.models.dto.auth.AuthenticationDTO;
import tipone.buone.api.vehiclemanagement.services.AccountService;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Authentication", description = "APIs to handle authentication features")
public class AuthController {
    private final AccountService accountService;

    @PostMapping("/forgot-password")
    public ApiResponse forgotPassword(@RequestBody ForgotPasswordDTO forgotPasswordDTO){
        accountService.forgotPassword(forgotPasswordDTO);
        ApiResponse apiResponse = new ApiResponse();
        apiResponse.setCode(HttpStatus.OK.value());
        apiResponse.setStatus(HttpStatus.OK.getReasonPhrase());
        apiResponse.setMessage(MessageConstant.RESEND_OTP_SUCCESS);
        return apiResponse;
    }

    @PostMapping("/verify-otp")
    public ApiResponse verifyOtp(@RequestBody OtpVerificationDTO otpVerificationDTO){
        accountService.verifyOtp(otpVerificationDTO);
        ApiResponse apiResponse = new ApiResponse();
        apiResponse.setCode(HttpStatus.OK.value());
        apiResponse.setStatus(HttpStatus.OK.getReasonPhrase());
        apiResponse.setMessage(MessageConstant.VERIFY_SUCCESS);
        return apiResponse;
    }

    @PostMapping("/reset-password")
    public ApiResponse resetPassword(@RequestBody UpdatePasswordDTO updatePasswordDTO){
        accountService.updatePassword(updatePasswordDTO);
        ApiResponse apiResponse = new ApiResponse();
        apiResponse.setCode(HttpStatus.OK.value());
        apiResponse.setStatus(HttpStatus.OK.getReasonPhrase());
        apiResponse.setMessage(MessageConstant.RESET_PASSWORD_SUCCESS);
        return apiResponse;
    }

    @PostMapping("/login")
    @Operation(summary = "Login", description = "API allows user to login using email and password")
    public ApiResponse login(@RequestBody LoginDTO loginDTO){
        AuthenticationDTO authenticationDTO = accountService.login(loginDTO);
        return new ApiResponse(MessageConstant.LOGIN_SUCCESS, authenticationDTO);
    }

    @PostMapping("/register")
    public ApiResponse register(@Valid @RequestBody RegisterDTO registerDTO){
        accountService.register(registerDTO);
        ApiResponse apiResponse = new ApiResponse();
        apiResponse.setCode(HttpStatus.OK.value());
        apiResponse.setStatus(HttpStatus.OK.getReasonPhrase());
        apiResponse.setMessage(MessageConstant.REGISTER_SUCCESS);
        return apiResponse;
    }

    @PostMapping("/verify-registration")
    public ApiResponse verifyRegistrationByOtp(@RequestBody OtpVerificationDTO otpVerificationDTO){
        accountService.verifyRegistrationByOtp(otpVerificationDTO);
        ApiResponse apiResponse = new ApiResponse();
        apiResponse.setCode(HttpStatus.CREATED.value());
        apiResponse.setStatus(HttpStatus.CREATED.getReasonPhrase());
        apiResponse.setMessage(MessageConstant.VERIFY_REGISTRATION_SUCCESS);
        return apiResponse;
    }

    @PostMapping("/resend-otp")
    public ApiResponse resendOtpForRegister(@RequestBody ForgotPasswordDTO forgotPasswordDTO){
        accountService.resendOtpForRegister(forgotPasswordDTO);
        ApiResponse apiResponse = new ApiResponse();
        apiResponse.setCode(HttpStatus.OK.value());
        apiResponse.setStatus(HttpStatus.OK.getReasonPhrase());
        apiResponse.setMessage(MessageConstant.RESEND_OTP_SUCCESS);
        return apiResponse;
    }
}