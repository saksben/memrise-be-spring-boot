package com.memrise.backend.services;

import com.memrise.backend.repositories.UserRepository;
import com.memrise.backend.repositories.LanguageRepository;
import com.memrise.backend.dto.CreateCourseDto;
import com.memrise.backend.dto.UpdateCourseDto;
import com.memrise.backend.mappers.CourseMapper;
import com.memrise.backend.models.Course;
import com.memrise.backend.models.Language;
import com.memrise.backend.repositories.CourseRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import com.memrise.backend.models.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;

import java.util.List;

@Service
public class CourseService {

    @Autowired 
    private CourseRepository courseRepository;
    @Autowired 
    private UserRepository userRepository;
    @Autowired 
    private LanguageRepository languageRepository;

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
        // Course course = new Course();
        // course.setName(dto.getName());
        // course.setSlug(dto.getSlug());
        // course.setDescription(dto.getDescription());

        User author = userRepository.findById(dto.getAuthorId())
            .orElseThrow(() -> new RuntimeException("Author not found"));

        Language knownLang = languageRepository.findById(dto.getKnownLanguageId())
            .orElseThrow(() -> new RuntimeException("Known language not found"));

        Language learnLang = languageRepository.findById(dto.getLearnLanguageId())
            .orElseThrow(() -> new RuntimeException("Learn language not found"));

        Course course = CourseMapper.fromCreateDto(dto, author, knownLang, learnLang);
        return courseRepository.save(course);
    }

    // Update Course
    public Course update(Long id, UpdateCourseDto dto) {
        Course course = courseRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Course not found"));

        if (dto.getName() != null) course.setName(dto.getName());
        if (dto.getSlug() != null) course.setSlug(dto.getSlug());
        if (dto.getDescription() != null) course.setDescription(dto.getDescription());

        if (dto.getAuthorId() != null) {
            User author = userRepository.findById(dto.getAuthorId())
                .orElseThrow(() -> new RuntimeException("Author not found"));
            course.setAuthor(author);
        }

        if (dto.getKnownLanguageId() != null) {
            Language knownLang = languageRepository.findById(dto.getKnownLanguageId())
                .orElseThrow(() -> new RuntimeException("Known language not found"));
            course.setKnownLanguage(knownLang);
        }

        if (dto.getLearnLanguageId() != null) {
            Language learnLang = languageRepository.findById(dto.getLearnLanguageId())
                .orElseThrow(() -> new RuntimeException("Learn language not found"));
            course.setLearnLanguage(learnLang);
        }

        return courseRepository.save(course);
    }

    // Delete Course. Related lessons and enrollments should be deleted automatically
    public void delete(Long id) {
        Course course = findOne(id);
        courseRepository.delete(course);
    }
}
