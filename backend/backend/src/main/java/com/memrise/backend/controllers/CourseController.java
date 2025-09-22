package com.memrise.backend.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.memrise.backend.dto.CourseDto;
import com.memrise.backend.dto.CreateCourseDto;
import com.memrise.backend.dto.UpdateCourseDto;
import com.memrise.backend.mappers.CourseMapper;
import com.memrise.backend.models.Course;
import com.memrise.backend.repositories.CourseRepository;
import com.memrise.backend.services.CourseService;

import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    // CRUD routes
    @GetMapping
    public List<Course> findAll() {
        return courseService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CourseDto> getCourse(@PathVariable Long id) {
        return courseRepository.findById(id)
            .map(course -> ResponseEntity.ok(CourseMapper.toDto(course)))
            .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<CourseDto> createCourse(@RequestBody CreateCourseDto dto) {
        Course course = courseService.create(dto);
        return ResponseEntity.ok(CourseMapper.toDto(course));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<CourseDto> updateCourse(
        @PathVariable Long id,
        @RequestBody UpdateCourseDto dto
    ) {
        Course updated = courseService.update(id, dto);
        return ResponseEntity.ok(CourseMapper.toDto(updated));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        courseService.delete(id);
    }
}
