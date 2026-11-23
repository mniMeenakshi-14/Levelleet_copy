package com.levelleet.levelleet_backend.controller;

import com.levelleet.levelleet_backend.entity.Level;
import com.levelleet.levelleet_backend.service.LevelService;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/levels")
@CrossOrigin(origins = "*")
public class LevelController {

    private final LevelService levelService;

    public LevelController(LevelService levelService) {
        this.levelService = levelService;
    }

    @GetMapping
    public List<Level> getAllLevels() {
        return levelService.getAllLevels();
    }

    @GetMapping("/{id}")
    public Level getLevelById(@PathVariable("id") Integer id) {
        return levelService.getLevelById(id);
    }

    @GetMapping("/language/{languageId}")
    public List<Level> getLevelsByLanguageId(
            @PathVariable("languageId") Integer languageId) {
        return levelService.getLevelsByLanguageId(languageId);
    }
}
