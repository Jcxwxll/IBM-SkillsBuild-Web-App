package com.group13.skillsbuildapp.service;

import com.group13.skillsbuildapp.model.User;
import com.group13.skillsbuildapp.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
        // Alternatively, you could @Autowired a passwordEncoder bean from SecurityConfig
        this.passwordEncoder = new BCryptPasswordEncoder();
    }

    public String encodePassword(String rawPassword) {
        return passwordEncoder.encode(rawPassword);
    }

    public void registerUser(String name, String email, String password) {
        // Example check for existing user
        Optional<User> existing = userRepository.findByEmail(email);
        if (existing.isPresent()) {
            throw new RuntimeException("Email " + email + " is already taken");
        }

        String hashedPassword = passwordEncoder.encode(password);
        User newUser = new User(name, email, hashedPassword, "ROLE_USER");
        userRepository.save(newUser);
    }

    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    public void updateUserProfile(Long userId, String name,
                                  String bio, String preferredLearningTopic) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found."));

        user.setName(name);
        user.setBio(bio);
        user.setPreferredLearningTopic(preferredLearningTopic);

        userRepository.save(user);
    }

    public void updateUserProfilePictureBlob(Long userId, byte[] pictureBytes) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found."));
        user.setProfilePicture(pictureBytes);
        userRepository.save(user);
    }

    // ============= NEW METHOD FOR FORGOT PASSWORD (SIMPLE) =============
    public void resetPasswordByEmail(String email, String newPassword) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("No account found with that email."));
        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);
    }
}
