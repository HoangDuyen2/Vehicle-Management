package tipone.buone.api.vehiclemanagement.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tipone.buone.api.vehiclemanagement.common.base.ApiResponse;
import tipone.buone.api.vehiclemanagement.common.constants.MessageConstant;
import tipone.buone.api.vehiclemanagement.models.dto.auth.ForgotPasswordDTO;
import tipone.buone.api.vehiclemanagement.models.dto.auth.OtpVerificationDTO;
import tipone.buone.api.vehiclemanagement.models.dto.auth.UpdatePasswordDTO;
import tipone.buone.api.vehiclemanagement.services.AccountService;
import tipone.buone.api.vehiclemanagement.models.dto.LoginRequestDTO;
import tipone.buone.api.vehiclemanagement.models.dto.LoginResponseDTO;
import tipone.buone.api.vehiclemanagement.services.AuthService;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Authentication", description = "APIs to handle authentication features")
public class AuthController {
    private final AccountService accountService;
    private final AuthService authService;

    @PostMapping("/login")
    @Operation(summary = "Login", description = "API allows user to login using email and password")
    public ApiResponse<LoginResponseDTO> login(@RequestBody LoginRequestDTO loginRequestDTO){
        LoginResponseDTO loginResponseDTO = authService.login(loginRequestDTO);
        return new ApiResponse<>(MessageConstant.LOGIN_SUCCESS, loginResponseDTO);
    }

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
}