package bd.edu.seu.library_management_system.authentication.service;

import bd.edu.seu.library_management_system.authentication.model.User;
import bd.edu.seu.library_management_system.authentication.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Optional<User> findByEmailOrUsername(String identifier) {
        Optional<User> byEmail = userRepository.findByEmail(identifier);
        return byEmail.isPresent() ? byEmail : userRepository.findByUsername(identifier);
    }

    @Transactional
    public User registerUser(String username, String email, String rawPassword, User.Role role) {
        User user = new User();
        user.setUsername(username);
        user.setEmail(email);
        user.setPasswordHash(passwordEncoder.encode(rawPassword));
        user.setRole(role == null ? User.Role.USER : role);
        return userRepository.save(user);
    }
}




