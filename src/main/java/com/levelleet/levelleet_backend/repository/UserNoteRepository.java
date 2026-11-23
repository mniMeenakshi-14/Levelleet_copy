package com.levelleet.levelleet_backend.repository;

import com.levelleet.levelleet_backend.entity.UserNote;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface UserNoteRepository extends JpaRepository<UserNote, Long> {

    List<UserNote> findByUserId(Long userId);

    List<UserNote> findByUserIdAndIsFavorite(Long userId, Boolean isFavorite);
}
