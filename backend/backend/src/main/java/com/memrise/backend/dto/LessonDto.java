package com.memrise.backend.dto;

import lombok.Data;
import java.util.List;

@Data
public class LessonDto {
    private Long id;
    private String name;
    private int lessonIndex;
    private List<WordDto> words;
    private Long courseId;
}
