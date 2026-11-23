package com.levelleet.levelleet_backend.repository;

import com.levelleet.levelleet_backend.entity.Level;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface LevelRepository extends JpaRepository<Level, Integer> {

    List<Level> findByLanguageId(Integer languageId);
}
