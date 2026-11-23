package com.levelleet.levelleet_backend.service;

import com.levelleet.levelleet_backend.entity.Language;
import com.levelleet.levelleet_backend.repository.LanguageRepository;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class LanguageService {

    private final LanguageRepository languageRepository;

    public LanguageService(LanguageRepository languageRepository) {
        this.languageRepository = languageRepository;
    }

    public List<Language> getAllLanguages() {
        return languageRepository.findAll();
    }

    public Language getLanguageById(Integer id) {
        return languageRepository.findById(id).orElse(null);
    }
}
