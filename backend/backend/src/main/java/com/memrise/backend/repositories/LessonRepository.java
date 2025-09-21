package com.memrise.backend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.memrise.backend.models.Lesson;

public interface LessonRepository extends JpaRepository<Lesson, Long> {
}
