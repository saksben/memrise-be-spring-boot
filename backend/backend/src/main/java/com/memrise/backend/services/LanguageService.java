package com.memrise.backend.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.memrise.backend.dto.CreateLanguageDto;
import com.memrise.backend.dto.UpdateLanguageDto;
import com.memrise.backend.models.Language;
import com.memrise.backend.repositories.LanguageRepository;

import java.util.List;

@Service
public class LanguageService {

    private final LanguageRepository languageRepository;

    public LanguageService(LanguageRepository languageRepository) {
        this.languageRepository = languageRepository;
    }

    // Find all Languages
    public List<Language> findAll() {
        return languageRepository.findAll();
    }

    // Find one Language
    public Language findOne(Long id) {
        return languageRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Language with ID " + id + " not found"));
    }

    // Create Language
    @Transactional // Creates a transaction in db. All changes in this method either commit together or rollback if exception occurs. Useful when multiple entities are modified at once
    public Language create(CreateLanguageDto dto) {
        Language language = new Language();
        language.setName(dto.getName());
        language.setSlug(dto.getSlug());
        return languageRepository.save(language);
    }

    // Update Language
    @Transactional
    public Language update(Long id, UpdateLanguageDto dto) {
        Language language = findOne(id);
        if (dto.getName() != null) language.setName(dto.getName());
        if (dto.getSlug() != null) language.setSlug(dto.getSlug());
        return languageRepository.save(language);
    }

    // Delete Language
    @Transactional
    public void delete(Long id) {
        Language language = findOne(id);
        languageRepository.delete(language);
    }
}
