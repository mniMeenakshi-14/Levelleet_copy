package com.levelleet.levelleet_backend.controller;

import com.levelleet.levelleet_backend.dto.SubmitAnswerRequest;
import com.levelleet.levelleet_backend.dto.AnswerSummaryResponse;
import com.levelleet.levelleet_backend.entity.User;
import com.levelleet.levelleet_backend.entity.UserAnswer;
import com.levelleet.levelleet_backend.repository.UserRepository;
import com.levelleet.levelleet_backend.repository.UserAnswerRepository;
import com.levelleet.levelleet_backend.service.UserAnswerService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/answers")
public class UserAnswerController {

    private final UserAnswerService answerService;
    private final UserRepository userRepository;
    private final UserAnswerRepository answerRepository;

    public UserAnswerController(
            UserAnswerService answerService,
            UserRepository userRepository,
            UserAnswerRepository answerRepository) {

        this.answerService = answerService;
        this.userRepository = userRepository;
        this.answerRepository = answerRepository;
    }

    // Submit an answer
    @PostMapping("/submit")
    public ResponseEntity<UserAnswer> submitAnswer(
            @RequestBody SubmitAnswerRequest request,
            Authentication authentication) {

        User user = userRepository
                .findByEmail(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        UserAnswer answer = answerService.submitAnswer(
                user.getUserId(),
                request.getQuestionId(),
                request.getSelectedOptionId()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(answer);
    }

    // Get logged-in user's answer history
    @GetMapping
    public ResponseEntity<List<UserAnswer>> getAnswerHistory(
            Authentication authentication) {

        User user = userRepository
                .findByEmail(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<UserAnswer> answers
                = answerRepository.findByUserId(user.getUserId());

        return ResponseEntity.ok(answers);
    }

    // Get logged-in user's answer performance summary
    @GetMapping("/summary")
    public ResponseEntity<AnswerSummaryResponse> getAnswerSummary(
            Authentication authentication) {

        User user = userRepository
                .findByEmail(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        AnswerSummaryResponse summary
                = answerService.getAnswerSummary(user.getUserId());

        return ResponseEntity.ok(summary);
    }
}
