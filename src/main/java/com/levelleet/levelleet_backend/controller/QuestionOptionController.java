package com.levelleet.levelleet_backend.controller;

import com.levelleet.levelleet_backend.dto.QuestionOptionResponse;
import com.levelleet.levelleet_backend.service.QuestionOptionService;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/question-options")
@CrossOrigin(origins = "*")
public class QuestionOptionController {

    private final QuestionOptionService questionOptionService;

    public QuestionOptionController(QuestionOptionService questionOptionService) {
        this.questionOptionService = questionOptionService;
    }

    @GetMapping
    public List<QuestionOptionResponse> getAllOptions() {
        return questionOptionService.getAllOptions();
    }

    @GetMapping("/{id}")
    public QuestionOptionResponse getOptionById(@PathVariable("id") Long id) {
        return questionOptionService.getOptionById(id);
    }

    @GetMapping("/question/{questionId}")
    public List<QuestionOptionResponse> getOptionsByQuestionId(
            @PathVariable("questionId") Long questionId) {
        return questionOptionService.getOptionsByQuestionId(questionId);
    }
}
