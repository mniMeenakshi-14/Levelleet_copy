package com.levelleet.levelleet_backend.service;

import com.levelleet.levelleet_backend.dto.UserRegistrationRequest;
import com.levelleet.levelleet_backend.dto.UserResponse;
import com.levelleet.levelleet_backend.dto.LoginRequest;
import com.levelleet.levelleet_backend.dto.LoginResponse;
import com.levelleet.levelleet_backend.entity.User;
import com.levelleet.levelleet_backend.repository.UserRepository;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public UserService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    // ================= USER REGISTRATION =================
    public UserResponse registerUser(UserRegistrationRequest request) {

        if (request.getUsername() == null
                || request.getUsername().isBlank()) {
            throw new IllegalArgumentException("Username is required");
        }

        if (request.getEmail() == null
                || request.getEmail().isBlank()) {
            throw new IllegalArgumentException("Email is required");
        }

        if (request.getPassword() == null
                || request.getPassword().length() < 8) {
            throw new IllegalArgumentException(
                    "Password must contain at least 8 characters");
        }

        String username = request.getUsername().trim();
        String email = request.getEmail().trim().toLowerCase();

        if (userRepository.findByUsername(username).isPresent()) {
            throw new IllegalArgumentException("Username already exists");
        }

        if (userRepository.findByEmail(email).isPresent()) {
            throw new IllegalArgumentException("Email already exists");
        }

        User user = new User();

        user.setUsername(username);
        user.setEmail(email);

        // Encrypt password using BCrypt
        user.setPasswordHash(
                passwordEncoder.encode(request.getPassword())
        );

        user.setDisplayName(request.getDisplayName());
        user.setCreatedAt(LocalDateTime.now());
        user.setIsActive(true);

        User savedUser = userRepository.save(user);

        return new UserResponse(
                savedUser.getUserId(),
                savedUser.getUsername(),
                savedUser.getEmail(),
                savedUser.getDisplayName(),
                savedUser.getCreatedAt(),
                savedUser.getIsActive()
        );
    }

    // ================= USER LOGIN =================
    public LoginResponse loginUser(LoginRequest request) {

        if (request.getEmail() == null
                || request.getEmail().isBlank()
                || request.getPassword() == null
                || request.getPassword().isBlank()) {
            throw new IllegalArgumentException(
                    "Email and password are required");
        }

        String email = request.getEmail().trim().toLowerCase();

        System.out.println("========== LOGIN DEBUG ==========");

        // Find user by email
        Optional<User> optionalUser
                = userRepository.findByEmail(email);

        System.out.println("USER FOUND: " + optionalUser.isPresent());

        if (optionalUser.isEmpty()) {
            System.out.println("LOGIN FAILED: User not found");
            System.out.println("=================================");
            throw new IllegalArgumentException(
                    "Invalid email or password");
        }

        User user = optionalUser.get();

        // Check account status
        System.out.println("ACCOUNT ACTIVE: " + user.getIsActive());

        if (!Boolean.TRUE.equals(user.getIsActive())) {
            System.out.println("LOGIN FAILED: Account inactive");
            System.out.println("=================================");
            throw new IllegalArgumentException("Account is inactive");
        }

        // Verify password
        boolean passwordMatches = passwordEncoder.matches(
                request.getPassword(),
                user.getPasswordHash()
        );

        System.out.println("PASSWORD MATCHES: " + passwordMatches);
        System.out.println("=================================");

        if (!passwordMatches) {
            throw new IllegalArgumentException(
                    "Invalid email or password");
        }

        // Generate JWT token
        String token = jwtService.generateToken(user.getEmail());

        // Return safe user details
        UserResponse userResponse = new UserResponse(
                user.getUserId(),
                user.getUsername(),
                user.getEmail(),
                user.getDisplayName(),
                user.getCreatedAt(),
                user.getIsActive()
        );

        return new LoginResponse(token, userResponse);
    }

    // ================= GET CURRENT USER =================
    public UserResponse getCurrentUser(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(()
                        -> new IllegalArgumentException("User not found")
                );

        return new UserResponse(
                user.getUserId(),
                user.getUsername(),
                user.getEmail(),
                user.getDisplayName(),
                user.getCreatedAt(),
                user.getIsActive()
        );
    }
}
