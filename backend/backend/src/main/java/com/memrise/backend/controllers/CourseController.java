package com.memrise.backend.controllers;

import org.springframework.web.bind.annotation.*;

import com.memrise.backend.dto.CreateCourseDto;
import com.memrise.backend.dto.UpdateCourseDto;
import com.memrise.backend.models.Course;
import com.memrise.backend.services.CourseService;

import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    // CRUD routes
    @GetMapping
    public List<Course> findAll() {
        return courseService.findAll();
    }

    @GetMapping("/{id}")
    public Course findOne(@PathVariable Long id) {
        return courseService.findOne(id);
    }

    @PostMapping
    public Course create(@RequestBody CreateCourseDto dto) {
        return courseService.create(dto);
    }

    @PatchMapping("/{id}")
    public Course update(@PathVariable Long id, @RequestBody UpdateCourseDto dto) {
        return courseService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        courseService.delete(id);
    }
}
