package n4d3sh1k4.expensCounter.service;

import lombok.RequiredArgsConstructor;
import n4d3sh1k4.expensCounter.dto.user.account.UserGetDTO;
import n4d3sh1k4.expensCounter.dto.user.auth.RegisterDTO;
import n4d3sh1k4.expensCounter.dto.user.account.UserChangeDTO;
import n4d3sh1k4.expensCounter.model.User;
import n4d3sh1k4.expensCounter.repository.RoleRepository;
import n4d3sh1k4.expensCounter.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.web.OffsetScrollPositionHandlerMethodArgumentResolverSupport;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserService {

    @Autowired
    private RoleRepository roleRepository;

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final OffsetScrollPositionHandlerMethodArgumentResolverSupport offsetScrollPositionHandlerMethodArgumentResolverSupport;

    public User findUser(UUID id) {
        Optional<User> optionalUser = userRepository.findById(id);
        return optionalUser.orElseThrow();
    }

    public User registerNewUser(RegisterDTO dto) {
        if (userRepository.findByUsername(dto.getUsername()) != null) {
            return null;
        }

        User user = new User();
        user.setUsername(dto.getUsername());
        user.setPasswordHash(passwordEncoder.encode(dto.getPassword()));
        user.setRoles(Arrays.asList(roleRepository.findByName("ROLE_USER")));
        return userRepository.save(user);
    }

    public User updateUser(String name, UserChangeDTO dto) {
        if (userRepository.findByUsername(name) == null) {
            return null;
        }

        User user = userRepository.findByUsername(name);

        if (dto.getNewPassword() != null || dto.getOldPassword() != null) {
            if (!passwordEncoder.matches(dto.getOldPassword(), user.getPasswordHash())) {
                throw new IllegalArgumentException("Old password is incorrect");
            }
            user.setPasswordHash(passwordEncoder.encode(dto.getNewPassword()));
        }
        user.setUsername(dto.getUsername());
        return userRepository.save(user);
    }

    public UserGetDTO getUserInfo(String name) {
        if (userRepository.findByUsername(name) == null) {
            return null;
        }
        return new UserGetDTO(userRepository.findByUsername(name).getUsername());
    }
}
