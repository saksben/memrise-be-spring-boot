package com.memrise.backend.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.memrise.backend.models.Course;
import com.memrise.backend.models.Lesson;

public interface LessonRepository extends JpaRepository<Lesson, Long> {
    Optional<Lesson> findByNameAndCourseId(String name, Long courseId);
    Optional<Lesson> findByNameAndCourse(String name, Course course);
}
