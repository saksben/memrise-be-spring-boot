package com.memrise.backend.mappers;

import com.memrise.backend.dto.LessonDto;
import com.memrise.backend.models.Lesson;

import java.util.List;
import java.util.stream.Collectors;

public class LessonMapper {

    public static LessonDto toDto(Lesson lesson) {
        if (lesson == null) return null;

        LessonDto dto = new LessonDto();
        dto.setId(lesson.getId());
        dto.setName(lesson.getName());
        dto.setLessonIndex(lesson.getLessonIndex());

        // ensure words is always a list
        dto.setWords(
            lesson.getWords() != null
                ? lesson.getWords().stream()
                      .map(WordMapper::toDto)
                      .collect(Collectors.toList())
                : List.of()
        );
        return dto;
    }
}
