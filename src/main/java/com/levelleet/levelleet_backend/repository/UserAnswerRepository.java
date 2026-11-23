package com.levelleet.levelleet_backend.repository;

import com.levelleet.levelleet_backend.entity.UserAnswer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserAnswerRepository extends JpaRepository<UserAnswer, Long> {

    List<UserAnswer> findByUserId(Long userId);

    List<UserAnswer> findByQuestionId(Long questionId);

    Optional<UserAnswer> findByUserIdAndQuestionId(
            Long userId,
            Long questionId
    );

    long countByUserIdAndQuestionIdInAndIsCorrectTrue(
            Long userId,
            List<Long> questionIds
    );
}
