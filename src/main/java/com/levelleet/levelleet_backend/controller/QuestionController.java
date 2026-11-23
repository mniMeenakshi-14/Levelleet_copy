package com.levelleet.levelleet_backend.controller;

import com.levelleet.levelleet_backend.entity.Question;
import com.levelleet.levelleet_backend.service.QuestionService;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/questions")
@CrossOrigin(origins = "*")
public class QuestionController {

    private final QuestionService questionService;

    public QuestionController(QuestionService questionService) {
        this.questionService = questionService;
    }

    @GetMapping
    public List<Question> getAllQuestions() {
        return questionService.getAllQuestions();
    }

    @GetMapping("/{id}")
    public Question getQuestionById(@PathVariable("id") Long id) {
        return questionService.getQuestionById(id);
    }

    @GetMapping("/topic/{topicId}")
    public List<Question> getQuestionsByTopicId(
            @PathVariable("topicId") Long topicId) {
        return questionService.getQuestionsByTopicId(topicId);
    }
}
