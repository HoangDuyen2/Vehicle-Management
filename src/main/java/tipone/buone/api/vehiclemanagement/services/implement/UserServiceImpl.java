package tipone.buone.api.vehiclemanagement.services.implement;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tipone.buone.api.vehiclemanagement.enums.Role;
import tipone.buone.api.vehiclemanagement.models.dto.LoginDTO;
import tipone.buone.api.vehiclemanagement.models.dto.UserDTO;
import tipone.buone.api.vehiclemanagement.models.entities.User;
import tipone.buone.api.vehiclemanagement.models.mappers.UserMapper;
import tipone.buone.api.vehiclemanagement.repositories.UserRepository;
import tipone.buone.api.vehiclemanagement.services.PasswordService;
import tipone.buone.api.vehiclemanagement.services.UserService;

import static tipone.buone.api.vehiclemanagement.common.constants.MessageConstant.*;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordService passwordService;
    private final UserMapper userMapper;

    @Override
    public UserDTO login(LoginDTO loginDTO) {
        User user = userRepository.findByUsername(loginDTO.getUsername())
                .orElseThrow(() -> new RuntimeException(LOGIN_FAILED));

        if (!passwordService.matches(loginDTO.getPassword(), user.getPassword())) {
            throw new RuntimeException(LOGIN_FAILED);
        }

        return userMapper.toDTO(user);
    }

    @Override
    public UserDTO register(LoginDTO loginDTO) {
        if (userRepository.findByUsername(loginDTO.getUsername()).isPresent()) {
            throw new RuntimeException(USER_ALREADY_EXISTS);
        }

        User newUser = new User();
        newUser.setUsername(loginDTO.getUsername());
        newUser.setPassword(passwordService.encryptPassword(loginDTO.getPassword()));
        newUser.setRole(Role.USER);

        return userMapper.toDTO(userRepository.save(newUser));
    }

    @Override
    public User findById(String id) {
        return userRepository.findById(id).orElseThrow(() -> new RuntimeException(USER_NOT_FOUND)) ;
    }

    @Override
    public UserDTO getUserById(String id) {
        return userMapper.toDTO(findById(id));
    }
}
