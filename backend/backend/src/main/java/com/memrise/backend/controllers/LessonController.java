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
    public Lesson update(@PathVariable String id, @RequestBody UpdateLessonDto dto) {
        System.out.println("id:" + id);
        System.out.println("data:" + dto);
        if (id == null || id.equals("undefined")) {
            throw new IllegalArgumentException("Lesson ID is missing or invalid");
        }
        Long lessonId = Long.parseLong(id);
        return lessonService.update(lessonId, dto);
    }

    // In case an update is sent without an id in the URL but is inside the body
    @PatchMapping
    public Lesson updateWithBody(@RequestBody UpdateLessonDto dto) {
        if (dto.getCourseId() == null) {
            throw new IllegalArgumentException("Lesson ID required");
        }
        return lessonService.update(dto.getCourseId(), dto);
    }


    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        lessonService.delete(id);
    }
}
