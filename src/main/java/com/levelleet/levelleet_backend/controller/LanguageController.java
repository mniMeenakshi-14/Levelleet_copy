package com.levelleet.levelleet_backend.controller;

import com.levelleet.levelleet_backend.entity.Language;
import com.levelleet.levelleet_backend.service.LanguageService;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/languages")
@CrossOrigin(origins = "*")
public class LanguageController {

    private final LanguageService languageService;

    public LanguageController(LanguageService languageService) {
        this.languageService = languageService;
    }

    @GetMapping
    public List<Language> getAllLanguages() {
        return languageService.getAllLanguages();
    }

    @GetMapping("/{id}")
    public Language getLanguageById(@PathVariable("id") Integer id) {
        return languageService.getLanguageById(id);
    }
}
