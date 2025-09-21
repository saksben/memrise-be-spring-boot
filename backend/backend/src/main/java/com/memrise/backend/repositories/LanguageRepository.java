package com.memrise.backend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.memrise.backend.models.Language;

public interface LanguageRepository extends JpaRepository<Language, Long> {
}
