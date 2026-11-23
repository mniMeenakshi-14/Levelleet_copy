package com.levelleet.levelleet_backend.service;

import com.levelleet.levelleet_backend.entity.LanguageIntroduction;
import com.levelleet.levelleet_backend.repository.LanguageIntroductionRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LanguageIntroductionService {

    private final LanguageIntroductionRepository introductionRepository;

    public LanguageIntroductionService(
            LanguageIntroductionRepository introductionRepository) {
        this.introductionRepository = introductionRepository;
    }

    public List<LanguageIntroduction> getAllIntroductions() {
        return introductionRepository.findAll();
    }

    public Optional<LanguageIntroduction> getIntroductionByLanguageId(
            Integer languageId) {
        return introductionRepository.findByLanguageId(languageId);
    }
}
