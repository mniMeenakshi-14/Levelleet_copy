package com.levelleet.levelleet_backend.service;

import com.levelleet.levelleet_backend.entity.Lesson;
import com.levelleet.levelleet_backend.repository.LessonRepository;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class LessonService {

    private final LessonRepository lessonRepository;

    public LessonService(LessonRepository lessonRepository) {
        this.lessonRepository = lessonRepository;
    }

    public List<Lesson> getAllLessons() {
        return lessonRepository.findByIsPublishedTrue();
    }

    public Lesson getLessonById(Long id) {
        return lessonRepository.findByIdAndIsPublishedTrue(id).orElse(null);
    }

    public List<Lesson> getLessonsByTopicId(Long topicId) {
        return lessonRepository.findByTopicIdAndIsPublishedTrue(topicId);
    }
}
