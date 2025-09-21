package com.memrise.backend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.memrise.backend.models.Course;

public interface CourseRepository extends JpaRepository<Course, Long> {
}