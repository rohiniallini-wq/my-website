
package sakhisetu_backend.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.core.Authentication;

import jakarta.validation.Valid;

import sakhisetu_backend.dto.RegisterRequest;
import sakhisetu_backend.dto.LoginRequest;
import sakhisetu_backend.dto.LoginResponse;
import sakhisetu_backend.dto.UserProfileResponse;
import sakhisetu_backend.dto.UpdateProfileRequest;
import sakhisetu_backend.dto.UpdateProfileResponse;
import sakhisetu_backend.service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // Registration API
    @PostMapping("/register")
    public String register(@Valid @RequestBody RegisterRequest request) {
        return userService.registerUser(request);
    }

    // Login API
    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {
        return userService.loginUser(request);
    }

    // Get User Profile
    @GetMapping("/profile")
    public UserProfileResponse profile(Authentication authentication) {
        return userService.getUserProfile(authentication.getName());
    }

    // Update User Profile
    @PutMapping("/profile")
    public UpdateProfileResponse updateProfile(
            Authentication authentication,
            @Valid @RequestBody UpdateProfileRequest request) {

        return userService.updateUserProfile(
                authentication.getName(),
                request
        );
    }
}
