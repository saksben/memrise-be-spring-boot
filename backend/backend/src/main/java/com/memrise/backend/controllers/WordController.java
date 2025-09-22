package com.memrise.backend.controllers;

import com.memrise.backend.models.Word;
import com.memrise.backend.services.WordService;
import com.memrise.backend.dto.CreateWordDto;
import com.memrise.backend.dto.UpdateWordDto;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/words")
public class WordController {

    private final WordService wordService;

    public WordController(WordService wordService) {
        this.wordService = wordService;
    }

    // CRUD routes
    @GetMapping
    public List<Word> findAll() {
        return wordService.findAll();
    }

    @GetMapping("/{id}")
    public Word findOne(@PathVariable Long id) {
        return wordService.findOne(id);
    }

    @PostMapping
    public Word create(@RequestBody CreateWordDto dto) {
        return wordService.create(dto);
    }

    @PatchMapping("/{id}")
    public Word update(@PathVariable Long id, @RequestBody UpdateWordDto dto) {
        return wordService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        wordService.delete(id);
    }
}
