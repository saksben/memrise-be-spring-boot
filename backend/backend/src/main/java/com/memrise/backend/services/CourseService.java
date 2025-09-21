package com.memrise.backend.services;

import com.memrise.backend.repositories.UserRepository;
import com.memrise.backend.repositories.LanguageRepository;
import com.memrise.backend.repositories.LessonRepository;
import com.memrise.backend.dto.CreateCourseDto;
import com.memrise.backend.dto.UpdateCourseDto;
import com.memrise.backend.models.Course;
import com.memrise.backend.repositories.CourseRepository;
import com.memrise.backend.repositories.EnrollmentRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;

@Service
public class CourseService {

    private final CourseRepository courseRepository;
    private final UserRepository userRepository;
    private final LanguageRepository languageRepository;

    public CourseService(CourseRepository courseRepository,
                         UserRepository userRepository,
                         LanguageRepository languageRepository) {
        this.courseRepository = courseRepository;
        this.userRepository = userRepository;
        this.languageRepository = languageRepository;
    }

    // Find all Courses
    public List<Course> findAll() {
        return courseRepository.findAll();
    }

    // Find one Course
    public Course findOne(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Course with id " + id + " not found"));
    }

    // Create Course
    public Course create(CreateCourseDto dto) {
        Course course = new Course();
        course.setName(dto.name);
        course.setSlug(dto.slug);
        course.setDescription(dto.description);

        course.setAuthor(userRepository.findById(dto.authorId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Author not found")));

        course.setKnownLanguage(languageRepository.findById(dto.knownLanguageId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Known language not found")));

        course.setLearnLanguage(languageRepository.findById(dto.learnLanguageId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Learn language not found")));

        return courseRepository.save(course);
    }

    // Update Course
    public Course update(Long id, UpdateCourseDto dto) {
        Course course = findOne(id);

        if (dto.name != null) course.setName(dto.name);
        if (dto.slug != null) course.setSlug(dto.slug);
        if (dto.description != null) course.setDescription(dto.description);

        if (dto.authorId != null) {
            course.setAuthor(userRepository.findById(dto.authorId)
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Author not found")));
        }

        if (dto.knownLanguageId != null) {
            course.setKnownLanguage(languageRepository.findById(dto.knownLanguageId)
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Known language not found")));
        }

        if (dto.learnLanguageId != null) {
            course.setLearnLanguage(languageRepository.findById(dto.learnLanguageId)
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Learn language not found")));
        }

        return courseRepository.save(course);
    }

    // Delete Course. Related lessons and enrollments should be deleted automatically
    public void delete(Long id) {
        Course course = findOne(id);
        courseRepository.delete(course);
    }
}
