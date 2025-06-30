package tipone.buone.api.vehiclemanagement.controllers;

import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tipone.buone.api.vehiclemanagement.common.base.ApiResponse;
import tipone.buone.api.vehiclemanagement.models.dto.UserDTO;
import tipone.buone.api.vehiclemanagement.services.UserService;

import static tipone.buone.api.vehiclemanagement.common.constants.MessageConstant.*;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('ROLE_ADMIN') or #id == authentication.name")
    public ApiResponse<UserDTO> getUserById(@PathVariable @NotBlank String id){
        return new ApiResponse<>(USER_FOUND_SUCCESS, userService.getUserById(id));
    }
}
