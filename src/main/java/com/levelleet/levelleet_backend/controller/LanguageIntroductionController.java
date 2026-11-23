package com.levelleet.levelleet_backend.controller;

import com.levelleet.levelleet_backend.entity.LanguageIntroduction;
import com.levelleet.levelleet_backend.service.LanguageIntroductionService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/language-introductions")
@CrossOrigin(origins = "*")
public class LanguageIntroductionController {

    private final LanguageIntroductionService introductionService;

    public LanguageIntroductionController(
            LanguageIntroductionService introductionService) {
        this.introductionService = introductionService;
    }

    @GetMapping
    public List<LanguageIntroduction> getAllIntroductions() {
        return introductionService.getAllIntroductions();
    }

    @GetMapping("/language/{languageId}")
    public ResponseEntity<LanguageIntroduction> getIntroductionByLanguageId(
            @PathVariable Integer languageId) {

        return introductionService
                .getIntroductionByLanguageId(languageId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
