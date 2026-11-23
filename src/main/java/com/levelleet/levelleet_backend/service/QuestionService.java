package com.levelleet.levelleet_backend.service;

import com.levelleet.levelleet_backend.entity.Question;
import com.levelleet.levelleet_backend.repository.QuestionRepository;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class QuestionService {

    private final QuestionRepository questionRepository;

    public QuestionService(QuestionRepository questionRepository) {
        this.questionRepository = questionRepository;
    }

    public List<Question> getAllQuestions() {
        return questionRepository.findByIsPublishedTrue();
    }

    public Question getQuestionById(Long id) {
        return questionRepository.findByQuestionIdAndIsPublishedTrue(id).orElse(null);
    }

    public List<Question> getQuestionsByTopicId(Long topicId) {
        return questionRepository.findByTopicIdAndIsPublishedTrue(topicId);
    }
}
