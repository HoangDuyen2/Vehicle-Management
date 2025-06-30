package tipone.buone.api.vehiclemanagement.services.implement;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tipone.buone.api.vehiclemanagement.enums.ErrorCode;
import tipone.buone.api.vehiclemanagement.enums.Role;
import tipone.buone.api.vehiclemanagement.exceptions.AppException;
import tipone.buone.api.vehiclemanagement.models.dto.LoginDTO;
import tipone.buone.api.vehiclemanagement.models.dto.RegisterDTO;
import tipone.buone.api.vehiclemanagement.models.dto.UserDTO;
import tipone.buone.api.vehiclemanagement.models.entities.User;
import tipone.buone.api.vehiclemanagement.models.mappers.UserMapper;
import tipone.buone.api.vehiclemanagement.repositories.UserRepository;
import tipone.buone.api.vehiclemanagement.services.PasswordService;
import tipone.buone.api.vehiclemanagement.services.UserService;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordService passwordService;
    private final UserMapper userMapper;

    @Override
    public UserDTO login(LoginDTO loginDTO) {
        User user = userRepository.findByUsername(loginDTO.getUsername())
                .orElseThrow(() -> new AppException(ErrorCode.INVALID_CREDENTIALS));

        if (!passwordService.matches(loginDTO.getPassword(), user.getPassword())) {
            throw new AppException(ErrorCode.INVALID_CREDENTIALS);
        }

        return userMapper.toDTO(user);
    }

    @Override
    public UserDTO register(RegisterDTO registerDTO) {

        if (userRepository.findByUsername(registerDTO.getUsername()).isPresent()) {
            throw new AppException(ErrorCode.RESOURCE_ALREADY_EXISTS, "Username");
        }

        try {
            User newUser = new User();
            newUser.setUsername(registerDTO.getUsername());
            newUser.setPassword(passwordService.encryptPassword(registerDTO.getPassword()));
            newUser.setRole(Role.USER);

            return userMapper.toDTO(userRepository.save(newUser));
        } catch (Exception e) {
            throw new AppException(ErrorCode.DATABASE_ERROR);
        }
    }

    @Override
    public User findById(String id) {
        return userRepository.findById(id).orElseThrow(() -> new AppException(ErrorCode.RESOURCE_NOT_FOUND)) ;
    }

    @Override
    public UserDTO getUserById(String id) {
        return userMapper.toDTO(findById(id));
    }
}
