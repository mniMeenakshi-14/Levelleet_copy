package com.levelleet.levelleet_backend.controller;

import com.levelleet.levelleet_backend.entity.User;
import com.levelleet.levelleet_backend.entity.UserProgress;
import com.levelleet.levelleet_backend.repository.UserRepository;
import com.levelleet.levelleet_backend.service.UserProgressService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/progress")
public class UserProgressController {

    private final UserProgressService progressService;
    private final UserRepository userRepository;

    public UserProgressController(
            UserProgressService progressService,
            UserRepository userRepository) {

        this.progressService = progressService;
        this.userRepository = userRepository;
    }

    // GET LOGGED-IN USER'S PROGRESS
    @GetMapping
    public ResponseEntity<?> getUserProgress(
            Authentication authentication) {

        try {
            Long userId = getUserId(authentication);

            List<UserProgress> progress
                    = progressService.getUserProgress(userId);

            return ResponseEntity.ok(progress);

        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", e.getMessage()));
        }
    }

    // START LEVEL
    @PostMapping("/start/{levelId}")
    public ResponseEntity<?> startLevel(
            @PathVariable Integer levelId,
            Authentication authentication) {

        try {
            if (levelId == null || levelId <= 0) {
                return ResponseEntity.badRequest()
                        .body(Map.of("message", "Invalid level ID"));
            }

            Long userId = getUserId(authentication);

            UserProgress progress
                    = progressService.startLevel(userId, levelId);

            return ResponseEntity.status(HttpStatus.OK)
                    .body(progress);

        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("message", e.getMessage()));

        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", e.getMessage()));
        }
    }

    // COMPLETE LEVEL
    @PutMapping("/complete/{levelId}")
    public ResponseEntity<?> completeLevel(
            @PathVariable Integer levelId,
            Authentication authentication) {

        try {
            if (levelId == null || levelId <= 0) {
                return ResponseEntity.badRequest()
                        .body(Map.of("message", "Invalid level ID"));
            }

            Long userId = getUserId(authentication);

            UserProgress progress
                    = progressService.completeLevel(userId, levelId);

            return ResponseEntity.ok(progress);

        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("message", e.getMessage()));

        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", e.getMessage()));
        }
    }

    // GET USER ID FROM AUTHENTICATED JWT
    private Long getUserId(Authentication authentication) {

        if (authentication == null
                || !authentication.isAuthenticated()) {

            throw new RuntimeException(
                    "User authentication required");
        }

        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(()
                        -> new RuntimeException("User not found"));

        return user.getUserId();
    }
}
