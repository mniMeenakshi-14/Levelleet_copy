package com.levelleet.levelleet_backend.service;

import com.levelleet.levelleet_backend.entity.LevelRevisionNote;
import com.levelleet.levelleet_backend.repository.LevelRevisionNoteRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LevelRevisionNoteService {

    private final LevelRevisionNoteRepository revisionNoteRepository;

    public LevelRevisionNoteService(
            LevelRevisionNoteRepository revisionNoteRepository) {
        this.revisionNoteRepository = revisionNoteRepository;
    }

    // Get all revision notes
    public List<LevelRevisionNote> getAllRevisionNotes() {
        return revisionNoteRepository.findAll();
    }

    // Get revision notes for a particular level
    public List<LevelRevisionNote> getRevisionNotesByLevel(Integer levelId) {
        return revisionNoteRepository.findByLevelId(levelId);
    }
}
