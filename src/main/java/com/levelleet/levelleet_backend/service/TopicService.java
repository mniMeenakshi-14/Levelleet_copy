package com.levelleet.levelleet_backend.service;

import com.levelleet.levelleet_backend.entity.Topic;
import com.levelleet.levelleet_backend.repository.TopicRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TopicService {

    private final TopicRepository topicRepository;

    public TopicService(TopicRepository topicRepository) {
        this.topicRepository = topicRepository;
    }

    // Get only published topics
    public List<Topic> getAllTopics() {
        return topicRepository.findByIsPublishedTrue();
    }

    // Get topic only if published
    public Topic getTopicById(Long id) {
        return topicRepository
                .findByIdAndIsPublishedTrue(id)
                .orElse(null);
    }

    // Get published topics belonging to a level
    public List<Topic> getTopicsByLevelId(Integer levelId) {
        return topicRepository
                .findByLevelIdAndIsPublishedTrue(levelId);
    }
}
