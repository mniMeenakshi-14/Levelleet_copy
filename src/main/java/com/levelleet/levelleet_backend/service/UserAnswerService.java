package com.levelleet.levelleet_backend.service;

import com.levelleet.levelleet_backend.dto.AnswerSummaryResponse;
import com.levelleet.levelleet_backend.entity.*;
import com.levelleet.levelleet_backend.repository.*;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class UserAnswerService {

    private final UserAnswerRepository answerRepository;
    private final QuestionRepository questionRepository;
    private final QuestionOptionRepository optionRepository;
    private final TopicRepository topicRepository;
    private final UserProgressService progressService;

    public UserAnswerService(
            UserAnswerRepository answerRepository,
            QuestionRepository questionRepository,
            QuestionOptionRepository optionRepository,
            TopicRepository topicRepository,
            UserProgressService progressService) {

        this.answerRepository = answerRepository;
        this.questionRepository = questionRepository;
        this.optionRepository = optionRepository;
        this.topicRepository = topicRepository;
        this.progressService = progressService;
    }

    // Submit and check an answer
    @Transactional
    public UserAnswer submitAnswer(
            Long userId,
            Long questionId,
            Long selectedOptionId) {

        // Allow only published questions
        Question question = questionRepository
                .findByQuestionIdAndIsPublishedTrue(questionId)
                .orElseThrow(()
                        -> new RuntimeException("Published question not found"));

        // Allow questions only under published topics
        Topic topic = topicRepository
                .findByIdAndIsPublishedTrue(question.getTopicId())
                .orElseThrow(()
                        -> new RuntimeException("Published topic not found"));

        QuestionOption option = optionRepository.findById(selectedOptionId)
                .orElseThrow(()
                        -> new RuntimeException("Option not found"));

        if (!option.getQuestionId().equals(questionId)) {
            throw new IllegalArgumentException(
                    "Selected option does not belong to this question");
        }

        if (answerRepository
                .findByUserIdAndQuestionId(userId, questionId)
                .isPresent()) {

            throw new IllegalArgumentException(
                    "You have already answered this question");
        }

        boolean correct = Boolean.TRUE.equals(option.getIsCorrect());

        int points = correct ? question.getPoints() : 0;

        UserAnswer answer = new UserAnswer();

        answer.setUserId(userId);
        answer.setQuestionId(questionId);
        answer.setSelectedOptionId(selectedOptionId);
        answer.setIsCorrect(correct);
        answer.setPointsAwarded(points);
        answer.setAnsweredAt(LocalDateTime.now());

        UserAnswer savedAnswer = answerRepository.save(answer);

        // Award XP and score for correct answers
        if (correct) {

            Integer levelId = topic.getLevelId();

            progressService.startLevel(userId, levelId);

            progressService.addPointsForCorrectAnswer(
                    userId,
                    levelId,
                    points
            );
        }

        return savedAnswer;
    }

    // Get logged-in user's performance summary
    public AnswerSummaryResponse getAnswerSummary(Long userId) {

        List<UserAnswer> answers
                = answerRepository.findByUserId(userId);

        long totalAttempted = answers.size();

        long correctAnswers = answers.stream()
                .filter(answer
                        -> Boolean.TRUE.equals(answer.getIsCorrect()))
                .count();

        long incorrectAnswers = totalAttempted - correctAnswers;

        int totalPoints = answers.stream()
                .mapToInt(UserAnswer::getPointsAwarded)
                .sum();

        double accuracyPercentage = totalAttempted == 0
                ? 0.0
                : (correctAnswers * 100.0) / totalAttempted;

        accuracyPercentage
                = Math.round(accuracyPercentage * 100.0) / 100.0;

        return new AnswerSummaryResponse(
                totalAttempted,
                correctAnswers,
                incorrectAnswers,
                totalPoints,
                accuracyPercentage
        );
    }
}
