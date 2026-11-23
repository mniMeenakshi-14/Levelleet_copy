package com.levelleet.levelleet_backend.service;

import com.levelleet.levelleet_backend.dto.UserNoteRequest;
import com.levelleet.levelleet_backend.entity.UserNote;
import com.levelleet.levelleet_backend.repository.UserNoteRepository;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class UserNoteService {

    private final UserNoteRepository noteRepository;

    public UserNoteService(UserNoteRepository noteRepository) {
        this.noteRepository = noteRepository;
    }

    // Create a new note
    public UserNote createNote(Long userId, UserNoteRequest request) {

        UserNote note = new UserNote();

        note.setUserId(userId);
        note.setLevelId(request.getLevelId());
        note.setTopicId(request.getTopicId());
        note.setNoteTitle(request.getNoteTitle());
        note.setNoteContent(request.getNoteContent());
        note.setIsFavorite(false);

        LocalDateTime now = LocalDateTime.now();

        note.setCreatedAt(now);
        note.setUpdatedAt(now);

        return noteRepository.save(note);
    }

    // Get all notes belonging to a user
    public List<UserNote> getUserNotes(Long userId) {
        return noteRepository.findByUserId(userId);
    }

    // Get favourite notes
    public List<UserNote> getFavoriteNotes(Long userId) {
        return noteRepository.findByUserIdAndIsFavorite(userId, true);
    }

    // Update an existing note
    public UserNote updateNote(
            Long noteId,
            Long userId,
            UserNoteRequest request) {

        UserNote note = getOwnedNote(noteId, userId);

        note.setLevelId(request.getLevelId());
        note.setTopicId(request.getTopicId());
        note.setNoteTitle(request.getNoteTitle());
        note.setNoteContent(request.getNoteContent());
        note.setUpdatedAt(LocalDateTime.now());

        return noteRepository.save(note);
    }

    // Mark or unmark a note as favourite
    public UserNote toggleFavorite(Long noteId, Long userId) {

        UserNote note = getOwnedNote(noteId, userId);

        note.setIsFavorite(!Boolean.TRUE.equals(note.getIsFavorite()));
        note.setUpdatedAt(LocalDateTime.now());

        return noteRepository.save(note);
    }

    // Delete a note
    public void deleteNote(Long noteId, Long userId) {

        UserNote note = getOwnedNote(noteId, userId);

        noteRepository.delete(note);
    }

    // Check whether the note belongs to the logged-in user
    private UserNote getOwnedNote(Long noteId, Long userId) {

        UserNote note = noteRepository.findById(noteId)
                .orElseThrow(()
                        -> new RuntimeException("Note not found"));

        if (!note.getUserId().equals(userId)) {
            throw new RuntimeException(
                    "You are not allowed to access this note");
        }

        return note;
    }
}
