package com.levelleet.levelleet_backend.controller;

import com.levelleet.levelleet_backend.entity.LevelRevisionNote;
import com.levelleet.levelleet_backend.service.LevelRevisionNoteService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/revision-notes")
public class LevelRevisionNoteController {

    private final LevelRevisionNoteService revisionNoteService;

    public LevelRevisionNoteController(
            LevelRevisionNoteService revisionNoteService) {
        this.revisionNoteService = revisionNoteService;
    }

    // Get all revision notes
    @GetMapping
    public ResponseEntity<List<LevelRevisionNote>> getAllRevisionNotes() {

        return ResponseEntity.ok(
                revisionNoteService.getAllRevisionNotes());
    }

    // Get revision notes by level ID
    @GetMapping("/level/{levelId}")
    public ResponseEntity<List<LevelRevisionNote>> getRevisionNotesByLevel(
            @PathVariable Integer levelId) {

        return ResponseEntity.ok(
                revisionNoteService.getRevisionNotesByLevel(levelId));
    }
}
