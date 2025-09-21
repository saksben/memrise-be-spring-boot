package com.memrise.backend.controllers;

import com.memrise.backend.models.Lesson;
import com.memrise.backend.services.LessonService;
import com.memrise.backend.dto.CreateLessonDto;
import com.memrise.backend.dto.UpdateLessonDto;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/lessons")
public class LessonController {

    private final LessonService lessonService;

    public LessonController(LessonService lessonService) {
        this.lessonService = lessonService;
    }

    // CRUD routes
    @GetMapping
    public List<Lesson> findAll() {
        return lessonService.findAll();
    }

    @GetMapping("/{id}")
    public Lesson findOne(@PathVariable Long id) {
        return lessonService.findOne(id);
    }

    @PostMapping
    public Lesson create(@RequestBody CreateLessonDto dto) {
        return lessonService.create(dto);
    }

    @PatchMapping("/{id}")
    public Lesson update(@PathVariable Long id, @RequestBody UpdateLessonDto dto) {
        return lessonService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        lessonService.delete(id);
    }
}
