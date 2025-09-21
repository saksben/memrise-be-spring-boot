package com.memrise.backend.services;

import com.memrise.backend.models.Lesson;
import com.memrise.backend.repositories.LessonRepository;
import com.memrise.backend.repositories.CourseRepository;
import com.memrise.backend.dto.CreateLessonDto;
import com.memrise.backend.dto.UpdateLessonDto;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;

@Service
public class LessonService {

    private final LessonRepository lessonRepository;
    private final CourseRepository courseRepository;

    public LessonService(LessonRepository lessonRepository, CourseRepository courseRepository) {
        this.lessonRepository = lessonRepository;
        this.courseRepository = courseRepository;
    }

    // Find all Lessons
    public List<Lesson> findAll() {
        return lessonRepository.findAll();
    }

    // Find one Lesson
    public Lesson findOne(Long id) {
        return lessonRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Lesson with id " + id + " not found"));
    }

    // Create Lesson
    public Lesson create(CreateLessonDto dto) {
        Lesson lesson = new Lesson();
        lesson.setName(dto.getName());
        lesson.setLessonIndex(dto.getLessonIndex());
        lesson.setCourse(courseRepository.findById(dto.getCourseId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Course not found")));
        return lessonRepository.save(lesson);
    }

    // Update Lesson
    public Lesson update(Long id, UpdateLessonDto dto) {
        Lesson lesson = findOne(id);

        if (dto.getName() != null) lesson.setName(dto.getName());
        if (dto.getLessonIndex() != null) lesson.setLessonIndex(dto.getLessonIndex());
        if (dto.getCourseId() != null) {
            lesson.setCourse(courseRepository.findById(dto.getCourseId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Course not found")));
        }

        return lessonRepository.save(lesson);
    }

    // Delete Lesson
    public void delete(Long id) {
        Lesson lesson = findOne(id);
        lessonRepository.delete(lesson);
    }
}
