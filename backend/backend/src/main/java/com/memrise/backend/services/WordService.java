package com.memrise.backend.services;

import com.memrise.backend.models.Word;
import com.memrise.backend.repositories.WordRepository;
import com.memrise.backend.repositories.LessonRepository;
import com.memrise.backend.dto.CreateWordDto;
import com.memrise.backend.dto.UpdateWordDto;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;

@Service
public class WordService {

    private final WordRepository wordRepository;
    private final LessonRepository lessonRepository;

    public WordService(WordRepository wordRepository, LessonRepository lessonRepository) {
        this.wordRepository = wordRepository;
        this.lessonRepository = lessonRepository;
    }

    // Find all Words
    public List<Word> findAll() {
        return wordRepository.findAll();
    }

    // Find one Word
    public Word findOne(Long id) {
        return wordRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Word with id " + id + " not found"));
    }

    // Create Word
    public Word create(CreateWordDto dto) {
        Word word = new Word();
        word.setName(dto.getName());
        word.setTranslation(dto.getTranslation());
        word.setLiteral(dto.getLiteral());
        word.setPronunciation(dto.getPronunciation());
        word.setPartOfSpeech(dto.getPartOfSpeech());
        word.setGender(dto.getGender());
        word.setMems(dto.getMems());
        word.setProgress(dto.getProgress() != null ? dto.getProgress() : 0);
        word.setIsDifficult(dto.getIsDifficult() != null ? dto.getIsDifficult() : false);
        word.setIsIgnored(dto.getIsIgnored() != null ? dto.getIsIgnored() : false);
        word.setTimeTilReview(dto.getTimeTilReview());

        word.setLesson(lessonRepository.findById(dto.getLessonId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Lesson not found")));

        return wordRepository.save(word);
    }

    // Update Word
    public Word update(Long id, UpdateWordDto dto) {
        Word word = findOne(id);

        if (dto.getName() != null) word.setName(dto.getName());
        if (dto.getTranslation() != null) word.setTranslation(dto.getTranslation());
        if (dto.getLiteral() != null) word.setLiteral(dto.getLiteral());
        if (dto.getPronunciation() != null) word.setPronunciation(dto.getPronunciation());
        if (dto.getPartOfSpeech() != null) word.setPartOfSpeech(dto.getPartOfSpeech());
        if (dto.getGender() != null) word.setGender(dto.getGender());
        if (dto.getMems() != null) word.setMems(dto.getMems());
        if (dto.getProgress() != null) word.setProgress(dto.getProgress());
        if (dto.getIsDifficult() != null) word.setIsDifficult(dto.getIsDifficult());
        if (dto.getIsIgnored() != null) word.setIsIgnored(dto.getIsIgnored());
        if (dto.getTimeTilReview() != null) word.setTimeTilReview(dto.getTimeTilReview());
        if (dto.getLessonId() != null) {
            word.setLesson(lessonRepository.findById(dto.getLessonId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Lesson not found")));
        }

        return wordRepository.save(word);
    }

    // Delete Word
    public void delete(Long id) {
        Word word = findOne(id);
        wordRepository.delete(word);
    }
}
