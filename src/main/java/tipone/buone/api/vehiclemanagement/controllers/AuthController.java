package tipone.buone.api.vehiclemanagement.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tipone.buone.api.vehiclemanagement.common.base.ApiResponse;
import tipone.buone.api.vehiclemanagement.common.constants.MessageConstant;
import tipone.buone.api.vehiclemanagement.models.dto.LoginRequestDTO;
import tipone.buone.api.vehiclemanagement.models.dto.LoginResponseDTO;
import tipone.buone.api.vehiclemanagement.services.AuthService;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Authentication", description = "APIs to handle authentication features")
public class AuthController {
    private final AuthService authService;

    @PostMapping("/login")
    @Operation(summary = "Login", description = "API allows user to login using email and password")
    public ApiResponse<LoginResponseDTO> login(@Valid @RequestBody LoginRequestDTO loginRequestDTO){
        LoginResponseDTO loginResponseDTO = authService.login(loginRequestDTO);
        log.info("Login successful for email: {}", loginRequestDTO.getEmail());
        return new ApiResponse<>(MessageConstant.LOGIN_SUCCESS, loginResponseDTO);
    }

    @PostMapping("/register")
    @Operation(summary = "Register", description = "API allows user to register new account")
    public ApiResponse<String> register(@Valid @RequestBody LoginRequestDTO loginRequestDTO) {
        String result = authService.register(loginRequestDTO);
        log.info("Registration successful for email: {}", loginRequestDTO.getEmail());
        return new ApiResponse<>("Dang ki thanh cong", result);
    }
}
