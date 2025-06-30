package tipone.buone.api.vehiclemanagement.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tipone.buone.api.vehiclemanagement.common.base.ApiResponse;
import tipone.buone.api.vehiclemanagement.models.dto.LoginDTO;
import tipone.buone.api.vehiclemanagement.models.dto.LoginResponseDTO;
import tipone.buone.api.vehiclemanagement.models.dto.RegisterDTO;
import tipone.buone.api.vehiclemanagement.models.dto.UserDTO;
import tipone.buone.api.vehiclemanagement.services.JwtService;
import tipone.buone.api.vehiclemanagement.services.UserService;

import tipone.buone.api.vehiclemanagement.common.constants.MessageConstant;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    public final UserService userService;
    public final JwtService jwtService;

    @PostMapping("/login")
    public ApiResponse<LoginResponseDTO> login(@Valid @RequestBody LoginDTO loginDTO) {
        UserDTO userDTO = userService.login(loginDTO);
        String token = jwtService.generateToken(userDTO.getId(), userDTO.getRole().name());

        return new ApiResponse<>(MessageConstant.LOGIN_SUCCESS, new LoginResponseDTO(token, userDTO));
    }

    @PostMapping("/register")
    public ApiResponse<UserDTO> register(@Valid @RequestBody RegisterDTO registerDTO) {
        return new ApiResponse<>(MessageConstant.REGISTER_SUCCESS, userService.register(registerDTO));
    }

}
