package com.levelleet.levelleet_backend.repository;

import com.levelleet.levelleet_backend.entity.LanguageIntroduction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface LanguageIntroductionRepository
        extends JpaRepository<LanguageIntroduction, Long> {

    Optional<LanguageIntroduction> findByLanguageId(Integer languageId);
}
