package com.levelleet.levelleet_backend.controller;

import com.levelleet.levelleet_backend.dto.UserNoteRequest;
import com.levelleet.levelleet_backend.entity.User;
import com.levelleet.levelleet_backend.entity.UserNote;
import com.levelleet.levelleet_backend.repository.UserRepository;
import com.levelleet.levelleet_backend.service.UserNoteService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notes")
public class UserNoteController {

    private final UserNoteService noteService;
    private final UserRepository userRepository;

    public UserNoteController(
            UserNoteService noteService,
            UserRepository userRepository) {

        this.noteService = noteService;
        this.userRepository = userRepository;
    }

    // Create a new note
    @PostMapping
    public ResponseEntity<UserNote> createNote(
            @RequestBody UserNoteRequest request,
            Authentication authentication) {

        User user = getLoggedInUser(authentication);

        UserNote note = noteService.createNote(
                user.getUserId(), request);

        return ResponseEntity.status(HttpStatus.CREATED).body(note);
    }

    // Get all notes
    @GetMapping
    public ResponseEntity<List<UserNote>> getUserNotes(
            Authentication authentication) {

        User user = getLoggedInUser(authentication);

        return ResponseEntity.ok(
                noteService.getUserNotes(user.getUserId()));
    }

    // Get favourite notes
    @GetMapping("/favorites")
    public ResponseEntity<List<UserNote>> getFavoriteNotes(
            Authentication authentication) {

        User user = getLoggedInUser(authentication);

        return ResponseEntity.ok(
                noteService.getFavoriteNotes(user.getUserId()));
    }

    // Update a note
    @PutMapping("/{noteId}")
    public ResponseEntity<UserNote> updateNote(
            @PathVariable Long noteId,
            @RequestBody UserNoteRequest request,
            Authentication authentication) {

        User user = getLoggedInUser(authentication);

        UserNote updatedNote = noteService.updateNote(
                noteId, user.getUserId(), request);

        return ResponseEntity.ok(updatedNote);
    }

    // Mark or unmark a note as favourite
    @PutMapping("/{noteId}/favorite")
    public ResponseEntity<UserNote> toggleFavorite(
            @PathVariable Long noteId,
            Authentication authentication) {

        User user = getLoggedInUser(authentication);

        UserNote updatedNote = noteService.toggleFavorite(
                noteId, user.getUserId());

        return ResponseEntity.ok(updatedNote);
    }

    // Delete a note
    @DeleteMapping("/{noteId}")
    public ResponseEntity<Void> deleteNote(
            @PathVariable Long noteId,
            Authentication authentication) {

        User user = getLoggedInUser(authentication);

        noteService.deleteNote(noteId, user.getUserId());

        return ResponseEntity.noContent().build();
    }

    // Identify the logged-in user
    private User getLoggedInUser(Authentication authentication) {

        return userRepository.findByEmail(authentication.getName())
                .orElseThrow(()
                        -> new RuntimeException("User not found"));
    }
}
