package com.levelleet.levelleet_backend.repository;

import com.levelleet.levelleet_backend.entity.Question;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface QuestionRepository extends JpaRepository<Question, Long> {

    List<Question> findByTopicId(Long topicId);

    List<Question> findByTopicIdAndIsPublishedTrue(Long topicId);

    List<Question> findByTopicIdInAndIsPublishedTrue(List<Long> topicIds);

    List<Question> findByIsPublishedTrue();

    Optional<Question> findByQuestionIdAndIsPublishedTrue(Long questionId);
}
