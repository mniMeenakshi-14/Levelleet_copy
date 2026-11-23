package com.levelleet.levelleet_backend.service;

import com.levelleet.levelleet_backend.entity.UserProgress;
import com.levelleet.levelleet_backend.entity.Topic;
import com.levelleet.levelleet_backend.entity.Question;
import com.levelleet.levelleet_backend.entity.Level;

import com.levelleet.levelleet_backend.repository.UserProgressRepository;
import com.levelleet.levelleet_backend.repository.TopicRepository;
import com.levelleet.levelleet_backend.repository.QuestionRepository;
import com.levelleet.levelleet_backend.repository.UserAnswerRepository;
import com.levelleet.levelleet_backend.repository.LevelRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Comparator;

@Service
public class UserProgressService {

    private final UserProgressRepository progressRepository;
    private final TopicRepository topicRepository;
    private final QuestionRepository questionRepository;
    private final UserAnswerRepository userAnswerRepository;
    private final LevelRepository levelRepository;

    public UserProgressService(
            UserProgressRepository progressRepository,
            TopicRepository topicRepository,
            QuestionRepository questionRepository,
            UserAnswerRepository userAnswerRepository,
            LevelRepository levelRepository) {

        this.progressRepository = progressRepository;
        this.topicRepository = topicRepository;
        this.questionRepository = questionRepository;
        this.userAnswerRepository = userAnswerRepository;
        this.levelRepository = levelRepository;
    }

    // GET USER PROGRESS
    public List<UserProgress> getUserProgress(Long userId) {

        return progressRepository.findByUserId(userId);
    }

    // START LEVEL WITH SEQUENTIAL UNLOCKING AND PUBLISHED CONTENT VALIDATION
    @Transactional
    public UserProgress startLevel(Long userId, Integer levelId) {

        // Check whether the requested level exists
        Level currentLevel = levelRepository.findById(levelId)
                .orElseThrow(()
                        -> new RuntimeException("Level not found"));

        // Check whether the level has published topics
        List<Topic> publishedTopics
                = topicRepository.findByLevelIdAndIsPublishedTrue(levelId);

        if (publishedTopics.isEmpty()) {

            throw new IllegalStateException(
                    "This level has no published topics yet.");
        }

        // Check whether the level has published questions
        List<Long> topicIds = publishedTopics.stream()
                .map(Topic::getId)
                .toList();

        List<Question> publishedQuestions
                = questionRepository.findByTopicIdInAndIsPublishedTrue(topicIds);

        if (publishedQuestions.isEmpty()) {

            throw new IllegalStateException(
                    "This level has no published questions yet.");
        }

        // Get all levels belonging to the same language
        List<Level> languageLevels
                = levelRepository.findByLanguageId(
                        currentLevel.getLanguageId());

        // Find the immediately previous level
        Level previousLevel = languageLevels.stream()
                .filter(level
                        -> level.getLevelOrder() < currentLevel.getLevelOrder())
                .max(Comparator.comparing(Level::getLevelOrder))
                .orElse(null);

        // Check previous level completion
        if (previousLevel != null) {

            UserProgress previousProgress = progressRepository
                    .findByUserIdAndLevelId(
                            userId,
                            previousLevel.getId())
                    .orElseThrow(()
                            -> new IllegalStateException(
                                    "Complete the previous level first."));

            if (!"COMPLETED".equals(
                    previousProgress.getProgressStatus())) {

                throw new IllegalStateException(
                        "Complete the previous level first.");
            }
        }

        // Return existing progress if already started
        return progressRepository
                .findByUserIdAndLevelId(userId, levelId)
                .orElseGet(() -> {

                    UserProgress progress = new UserProgress();

                    progress.setUserId(userId);
                    progress.setLevelId(levelId);
                    progress.setProgressStatus("IN_PROGRESS");
                    progress.setXpEarned(0);
                    progress.setScore(0);

                    LocalDateTime now = LocalDateTime.now();

                    progress.setStartedAt(now);
                    progress.setUpdatedAt(now);

                    return progressRepository.save(progress);
                });
    }

    // AUTOMATIC XP AND SCORE CALCULATION
    // Allows additional correct answers even after level completion
    @Transactional
    public UserProgress addPointsForCorrectAnswer(
            Long userId,
            Integer levelId,
            Integer points) {

        if (points == null || points <= 0) {

            throw new IllegalArgumentException(
                    "Points must be positive");
        }

        UserProgress progress = progressRepository
                .findByUserIdAndLevelId(userId, levelId)
                .orElseThrow(()
                        -> new RuntimeException(
                                "Level progress not found"));

        int currentXp = progress.getXpEarned() == null
                ? 0 : progress.getXpEarned();

        int currentScore = progress.getScore() == null
                ? 0 : progress.getScore();

        // Add XP
        progress.setXpEarned(
                Math.addExact(currentXp, points));

        // Add score
        progress.setScore(
                Math.addExact(currentScore, points));

        progress.setUpdatedAt(LocalDateTime.now());

        // Preserve existing progress status.
        // COMPLETED remains COMPLETED.
        return progressRepository.save(progress);
    }

    // COMPLETE LEVEL ONLY AFTER 100% CORRECT ANSWERS
    @Transactional
    public UserProgress completeLevel(
            Long userId,
            Integer levelId) {

        UserProgress progress = progressRepository
                .findByUserIdAndLevelId(userId, levelId)
                .orElseThrow(()
                        -> new RuntimeException(
                                "Level progress not found"));

        if ("COMPLETED".equals(
                progress.getProgressStatus())) {

            return progress;
        }

        // Get published topics
        List<Topic> topics
                = topicRepository.findByLevelIdAndIsPublishedTrue(levelId);

        if (topics.isEmpty()) {

            throw new IllegalStateException(
                    "This level has no published topics yet.");
        }

        List<Long> topicIds = topics.stream()
                .map(Topic::getId)
                .toList();

        // Get published questions
        List<Question> questions
                = questionRepository.findByTopicIdInAndIsPublishedTrue(
                        topicIds);

        if (questions.isEmpty()) {

            throw new IllegalStateException(
                    "This level has no published questions yet.");
        }

        List<Long> questionIds = questions.stream()
                .map(Question::getQuestionId)
                .toList();

        // Count correctly answered questions
        long correctAnswers
                = userAnswerRepository
                        .countByUserIdAndQuestionIdInAndIsCorrectTrue(
                                userId,
                                questionIds);

        // Require all published questions to be answered correctly
        if (correctAnswers != questions.size()) {

            throw new IllegalStateException(
                    "You must answer all published questions correctly. "
                    + "Correct answers: "
                    + correctAnswers
                    + "/"
                    + questions.size());
        }

        // Mark level as completed
        LocalDateTime now = LocalDateTime.now();

        progress.setProgressStatus("COMPLETED");
        progress.setCompletedAt(now);
        progress.setUpdatedAt(now);

        return progressRepository.save(progress);
    }
}
