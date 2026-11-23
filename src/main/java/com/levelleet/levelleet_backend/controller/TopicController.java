package com.levelleet.levelleet_backend.controller;

import com.levelleet.levelleet_backend.entity.Topic;
import com.levelleet.levelleet_backend.service.TopicService;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/topics")
@CrossOrigin(origins = "*")
public class TopicController {

    private final TopicService topicService;

    public TopicController(TopicService topicService) {
        this.topicService = topicService;
    }

    @GetMapping
    public List<Topic> getAllTopics() {
        return topicService.getAllTopics();
    }

    @GetMapping("/{id}")
    public Topic getTopicById(@PathVariable("id") Long id) {
        return topicService.getTopicById(id);
    }

    @GetMapping("/level/{levelId}")
    public List<Topic> getTopicsByLevelId(
            @PathVariable("levelId") Integer levelId) {
        return topicService.getTopicsByLevelId(levelId);
    }
}
