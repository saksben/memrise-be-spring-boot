package com.memrise.backend.mappers;

import com.memrise.backend.dto.WordDto;
import com.memrise.backend.models.Word;

public class WordMapper {

    public static WordDto toDto(Word word) {
        if (word == null) return null;

        WordDto dto = new WordDto();
        dto.setId(word.getId());
        dto.setName(word.getName());
        dto.setTranslation(word.getTranslation());
        dto.setLiteral(word.getLiteral());
        dto.setPronunciation(word.getPronunciation());
        dto.setPartOfSpeech(word.getPartOfSpeech());
        dto.setGender(word.getGender());
        dto.setMems(word.getMems());
        dto.setProgress(word.getProgress());
        dto.setDifficult(word.getIsDifficult());
        dto.setIgnored(word.getIsIgnored());
        dto.setTimeTilReview(word.getTimeTilReview());
        return dto;
    }
}
