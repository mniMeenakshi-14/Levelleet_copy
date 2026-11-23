package com.levelleet.levelleet_backend.repository;

import com.levelleet.levelleet_backend.entity.QuestionHint;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface QuestionHintRepository extends JpaRepository<QuestionHint, Long> {

    Optional<QuestionHint> findByQuestionId(Long questionId);

}
