package com.memrise.backend.services;

import com.memrise.backend.repositories.UserRepository;
import com.memrise.backend.repositories.LanguageRepository;
import com.memrise.backend.repositories.LessonRepository;
import com.memrise.backend.dto.CreateCourseDto;
import com.memrise.backend.dto.UpdateCourseDto;
import com.memrise.backend.models.Course;
import com.memrise.backend.repositories.CourseRepository;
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
        course.setName(dto.getName());
        course.setSlug(dto.getSlug());
        course.setDescription(dto.getDescription());

        course.setAuthor(userRepository.findById(dto.getAuthorId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Author not found")));

        course.setKnownLanguage(languageRepository.findById(dto.getKnownLanguageId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Known language not found")));

        course.setLearnLanguage(languageRepository.findById(dto.getLearnLanguageId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Learn language not found")));

        return courseRepository.save(course);
    }

    // Update Course
    public Course update(Long id, UpdateCourseDto dto) {
        Course course = findOne(id);

        if (dto.getName() != null) course.setName(dto.getName());
        if (dto.getSlug() != null) course.setSlug(dto.getSlug());
        if (dto.getDescription() != null) course.setDescription(dto.getDescription());

        if (dto.getAuthorId() != null) {
            course.setAuthor(userRepository.findById(dto.getAuthorId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Author not found")));
        }

        if (dto.getKnownLanguageId() != null) {
            course.setKnownLanguage(languageRepository.findById(dto.getKnownLanguageId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Known language not found")));
        }

        if (dto.getLearnLanguageId() != null) {
            course.setLearnLanguage(languageRepository.findById(dto.getLearnLanguageId())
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
