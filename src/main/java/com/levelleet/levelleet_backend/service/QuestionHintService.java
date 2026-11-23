package com.levelleet.levelleet_backend.service;

import com.levelleet.levelleet_backend.entity.QuestionHint;
import com.levelleet.levelleet_backend.repository.QuestionHintRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class QuestionHintService {

    private final QuestionHintRepository questionHintRepository;

    public QuestionHintService(QuestionHintRepository questionHintRepository) {
        this.questionHintRepository = questionHintRepository;
    }

    public QuestionHint saveHint(QuestionHint questionHint) {
        return questionHintRepository.save(questionHint);
    }

    public Optional<QuestionHint> getHintByQuestionId(Long questionId) {
        return questionHintRepository.findByQuestionId(questionId);
    }
}
