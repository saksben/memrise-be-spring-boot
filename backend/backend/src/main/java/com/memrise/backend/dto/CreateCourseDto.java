package com.memrise.backend.dto;

import lombok.Data;

@Data
public class CreateCourseDto {
    private String name;
    private String slug;
    private String description;
    private Long authorId;
    private Long knownLanguageId;
    private Long learnLanguageId;
}