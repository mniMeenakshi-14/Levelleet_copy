package com.levelleet.levelleet_backend.controller;

import com.levelleet.levelleet_backend.dto.UserRegistrationRequest;
import com.levelleet.levelleet_backend.dto.UserResponse;
import com.levelleet.levelleet_backend.dto.LoginRequest;
import com.levelleet.levelleet_backend.dto.LoginResponse;
import com.levelleet.levelleet_backend.service.UserService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // User Registration
    @PostMapping("/register")
    public ResponseEntity<UserResponse> registerUser(
            @RequestBody UserRegistrationRequest request) {

        UserResponse response = userService.registerUser(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // User Login
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> loginUser(
            @RequestBody LoginRequest request) {

        LoginResponse response = userService.loginUser(request);

        return ResponseEntity.ok(response);
    }

    // Get Currently Logged-in User (Protected API)
    @GetMapping("/me")
    public ResponseEntity<UserResponse> getCurrentUser(
            Authentication authentication) {

        String email = authentication.getName();

        UserResponse response = userService.getCurrentUser(email);

        return ResponseEntity.ok(response);
    }
}
