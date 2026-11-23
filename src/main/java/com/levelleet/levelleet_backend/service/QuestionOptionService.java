package com.levelleet.levelleet_backend.service;

import com.levelleet.levelleet_backend.dto.QuestionOptionResponse;
import com.levelleet.levelleet_backend.entity.QuestionOption;
import com.levelleet.levelleet_backend.repository.QuestionOptionRepository;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class QuestionOptionService {

    private final QuestionOptionRepository questionOptionRepository;

    public QuestionOptionService(QuestionOptionRepository questionOptionRepository) {
        this.questionOptionRepository = questionOptionRepository;
    }

    public List<QuestionOptionResponse> getAllOptions() {
        return questionOptionRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    public QuestionOptionResponse getOptionById(Long id) {
        return questionOptionRepository.findById(id)
                .map(this::convertToResponse)
                .orElse(null);
    }

    public List<QuestionOptionResponse> getOptionsByQuestionId(Long questionId) {
        return questionOptionRepository.findByQuestionId(questionId)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    private QuestionOptionResponse convertToResponse(QuestionOption option) {
        return new QuestionOptionResponse(
                option.getOptionId(),
                option.getQuestionId(),
                option.getOptionText(),
                option.getOptionOrder()
        );
    }
}
