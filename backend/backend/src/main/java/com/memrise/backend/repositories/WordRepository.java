package com.memrise.backend.repositories;

import com.memrise.backend.models.Word;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WordRepository extends JpaRepository<Word, Long> {
}
