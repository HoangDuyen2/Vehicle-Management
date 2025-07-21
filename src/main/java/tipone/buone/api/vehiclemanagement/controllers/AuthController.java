package tipone.buone.api.vehiclemanagement.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tipone.buone.api.vehiclemanagement.common.base.ApiResponse;
import tipone.buone.api.vehiclemanagement.common.base.ResponseFactory;
import tipone.buone.api.vehiclemanagement.common.constants.Constant;
import tipone.buone.api.vehiclemanagement.common.constants.MessageConstant;
import tipone.buone.api.vehiclemanagement.models.dto.auth.*;
import tipone.buone.api.vehiclemanagement.services.AccountService;
import tipone.buone.api.vehiclemanagement.services.AuthService;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@Tag(name = "Authentication", description = "APIs to handle authentication features")
public class AuthController {
    private final AccountService accountService;
    private final AuthService authService;

    @PostMapping("/forgot-password")
    public ResponseEntity<ApiResponse> forgotPassword(@RequestBody ForgotPasswordDTO forgotPasswordDTO) {
        accountService.forgotPassword(forgotPasswordDTO);
        return ResponseFactory.success(MessageConstant.RESEND_OTP_SUCCESS);
    }

    @PostMapping("/verify-otp")
    public ResponseEntity<ApiResponse> verifyOtp(@RequestBody OtpVerificationDTO otpVerificationDTO) {
        accountService.verifyOtp(otpVerificationDTO);
        return ResponseFactory.success(MessageConstant.VERIFY_SUCCESS);
    }

    @PostMapping("/reset-password")
    public ResponseEntity<ApiResponse> resetPassword(@RequestBody UpdatePasswordDTO updatePasswordDTO) {
        accountService.updatePassword(updatePasswordDTO);
        return ResponseFactory.success(MessageConstant.RESET_PASSWORD_SUCCESS);
    }

    @PostMapping("/login")
    @Operation(summary = "Login", description = "API allows user to login using email and password")
    public ResponseEntity<ApiResponse> login(@RequestBody LoginDTO loginDTO) {
        AuthenticationDTO authenticationDTO = accountService.login(loginDTO);
        return ResponseFactory.success(MessageConstant.LOGIN_SUCCESS, authenticationDTO);
    }

    @PostMapping("/register")
    public ResponseEntity<ApiResponse> register(@Valid @RequestBody RegisterDTO registerDTO) {
        accountService.register(registerDTO);
        return ResponseFactory.success(MessageConstant.REGISTER_SUCCESS);
    }

    @PostMapping("/verify-registration")
    public ResponseEntity<ApiResponse> verifyRegistrationByOtp(@RequestBody OtpVerificationDTO otpVerificationDTO) {
        accountService.verifyRegistrationByOtp(otpVerificationDTO);
        return ResponseFactory.created(MessageConstant.VERIFY_REGISTRATION_SUCCESS);
    }

    @PostMapping("/refresh-token")
    @Operation(summary = "Refresh Token", description = "Generate new access token using refresh token")
    public ResponseEntity<ApiResponse> refreshToken(@RequestHeader(Constant.REFRESH_TOKEN) String refreshToken){
        TokenDTO tokenDTO = authService.refreshToken(refreshToken);
        return ResponseFactory.success(MessageConstant.TOKEN_REFRESH_SUCCESS, tokenDTO);
    }

    @PostMapping("/logout")
    public ResponseEntity<ApiResponse> logout(@RequestHeader("Refresh-Token") String refreshToken){
        accountService.logout(refreshToken);
        return ResponseFactory.success(MessageConstant.LOGOUT_SUCCESS);
    }
}