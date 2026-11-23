package com.levelleet.levelleet_backend.repository;

import com.levelleet.levelleet_backend.entity.LevelRevisionNote;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface LevelRevisionNoteRepository
        extends JpaRepository<LevelRevisionNote, Long> {

    List<LevelRevisionNote> findByLevelId(Integer levelId);
}
