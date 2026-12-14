
package sakhisetu_backend.service;

import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;

import sakhisetu_backend.entity.User;
import sakhisetu_backend.repository.UserRepository;
import sakhisetu_backend.dto.RegisterRequest;
import sakhisetu_backend.dto.LoginRequest;
import sakhisetu_backend.dto.LoginResponse;
import sakhisetu_backend.dto.UserProfileResponse;
import sakhisetu_backend.dto.UpdateProfileRequest;
import sakhisetu_backend.dto.UpdateProfileResponse;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public UserService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder,
                       JwtService jwtService) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    // User Registration
    public String registerUser(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            return "Email already registered!";
        }

        User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());

        String encryptedPassword =
                passwordEncoder.encode(request.getPassword());

        user.setPassword(encryptedPassword);

        userRepository.save(user);

        return "Registration successful!";
    }

    // User Login
    public LoginResponse loginUser(LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElse(null);

        if (user == null) {
            return new LoginResponse("User not found!", null);
        }

        boolean passwordMatches = passwordEncoder.matches(
                request.getPassword(),
                user.getPassword()
        );

        if (passwordMatches) {

            String token = jwtService.generateToken(user.getEmail());

            return new LoginResponse("Login successful!", token);

        } else {
            return new LoginResponse("Invalid password!", null);
        }
    }

    // Get User Profile
    public UserProfileResponse getUserProfile(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                    new RuntimeException("User not found!")
                );

        return new UserProfileResponse(
                user.getId(),
                user.getName(),
                user.getEmail()
        );
    }

    // Update User Profile
    public UpdateProfileResponse updateUserProfile(
            String currentEmail,
            UpdateProfileRequest request) {

        User user = userRepository.findByEmail(currentEmail)
                .orElseThrow(() ->
                    new RuntimeException("User not found!")
                );

        if (!user.getEmail().equalsIgnoreCase(request.getEmail())
                && userRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException(
                    "This email is already registered!"
            );
        }

        user.setName(request.getName());
        user.setEmail(request.getEmail());

        userRepository.save(user);

        String newToken = jwtService.generateToken(user.getEmail());

        return new UpdateProfileResponse(
                "Profile updated successfully!",
                user.getId(),
                user.getName(),
                user.getEmail(),
                newToken
        );
    }
}
