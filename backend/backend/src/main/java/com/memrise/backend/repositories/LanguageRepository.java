package com.memrise.backend.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.memrise.backend.models.Language;

public interface LanguageRepository extends JpaRepository<Language, Long> {
    Optional<Language> findBySlug(String slug);
    Optional<Language> findByName(String name);
}
