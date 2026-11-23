package com.levelleet.levelleet_backend.controller;

import com.levelleet.levelleet_backend.entity.Lesson;
import com.levelleet.levelleet_backend.service.LessonService;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/lessons")
@CrossOrigin(origins = "*")
public class LessonController {

    private final LessonService lessonService;

    public LessonController(LessonService lessonService) {
        this.lessonService = lessonService;
    }

    @GetMapping
    public List<Lesson> getAllLessons() {
        return lessonService.getAllLessons();
    }

    @GetMapping("/{id}")
    public Lesson getLessonById(@PathVariable("id") Long id) {
        return lessonService.getLessonById(id);
    }

    @GetMapping("/topic/{topicId}")
    public List<Lesson> getLessonsByTopicId(
            @PathVariable("topicId") Long topicId) {
        return lessonService.getLessonsByTopicId(topicId);
    }
}
