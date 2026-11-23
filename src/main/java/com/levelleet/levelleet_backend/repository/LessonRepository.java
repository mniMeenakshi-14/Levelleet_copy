package com.levelleet.levelleet_backend.repository;

import com.levelleet.levelleet_backend.entity.Lesson;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface LessonRepository extends JpaRepository<Lesson, Long> {

    List<Lesson> findByTopicId(Long topicId);

    List<Lesson> findByTopicIdAndIsPublishedTrue(Long topicId);

    List<Lesson> findByIsPublishedTrue();

    Optional<Lesson> findByIdAndIsPublishedTrue(Long id);
}
