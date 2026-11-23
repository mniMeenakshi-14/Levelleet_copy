package com.levelleet.levelleet_backend.repository;

import com.levelleet.levelleet_backend.entity.Topic;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TopicRepository extends JpaRepository<Topic, Long> {

    // Existing methods
    List<Topic> findByLevelId(Integer levelId);

    List<Topic> findByLevelIdAndIsPublishedTrue(Integer levelId);

    // New methods: published topics only
    List<Topic> findByIsPublishedTrue();

    Optional<Topic> findByIdAndIsPublishedTrue(Long id);
}
