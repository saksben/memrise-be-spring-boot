package com.memrise.backend.controllers;

import org.springframework.web.bind.annotation.*;

import com.memrise.backend.dto.CreateLanguageDto;
import com.memrise.backend.dto.UpdateLanguageDto;
import com.memrise.backend.models.Language;
import com.memrise.backend.services.LanguageService;

import java.util.List;

@RestController
@RequestMapping("/languages")
public class LanguagesController {

    private final LanguageService languageService;

    public LanguagesController(LanguageService languageService) {
        this.languageService = languageService;
    }

    // CRUD routes
    @GetMapping
    public List<Language> findAll() {
        return languageService.findAll();
    }

    @GetMapping("/{id}")
    public Language findOne(@PathVariable Long id) {
        return languageService.findOne(id);
    }

    @PostMapping
    public Language create(@RequestBody CreateLanguageDto dto) {
        return languageService.create(dto);
    }

    @PatchMapping("/{id}")
    public Language update(@PathVariable Long id, @RequestBody UpdateLanguageDto dto) {
        return languageService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        languageService.delete(id);
    }
}
