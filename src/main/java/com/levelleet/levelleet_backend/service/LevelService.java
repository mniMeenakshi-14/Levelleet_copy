package com.levelleet.levelleet_backend.service;

import com.levelleet.levelleet_backend.entity.Level;
import com.levelleet.levelleet_backend.repository.LevelRepository;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class LevelService {

    private final LevelRepository levelRepository;

    public LevelService(LevelRepository levelRepository) {
        this.levelRepository = levelRepository;
    }

    public List<Level> getAllLevels() {
        return levelRepository.findAll();
    }

    public Level getLevelById(Integer id) {
        return levelRepository.findById(id).orElse(null);
    }

    public List<Level> getLevelsByLanguageId(Integer languageId) {
        return levelRepository.findByLanguageId(languageId);
    }
}
