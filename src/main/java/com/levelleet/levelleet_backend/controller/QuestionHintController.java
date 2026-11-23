package com.levelleet.levelleet_backend.controller;

import com.levelleet.levelleet_backend.entity.QuestionHint;
import com.levelleet.levelleet_backend.service.QuestionHintService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/question-hints")
public class QuestionHintController {

    private final QuestionHintService questionHintService;

    public QuestionHintController(QuestionHintService questionHintService) {
        this.questionHintService = questionHintService;
    }

    // Add or update a hint for a question
    @PostMapping
    public ResponseEntity<QuestionHint> saveHint(
            @RequestBody QuestionHint questionHint) {

        QuestionHint savedHint
                = questionHintService.saveHint(questionHint);

        return ResponseEntity.ok(savedHint);
    }

    // Get the hint for a particular question
    @GetMapping("/question/{questionId}")
    public ResponseEntity<QuestionHint> getHint(
            @PathVariable Long questionId) {

        return questionHintService.getHintByQuestionId(questionId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
