package com.memrise.backend.dto;

import lombok.Data;
import java.util.List;

@Data
public class CourseDto {
    private Long id;
    private String name;
    private String slug;
    private String description;
    private Long authorId;
    private Long knownLanguageId;
    private Long learnLanguageId;
    private List<LessonDto> lessons;
}
