package com.memrise.backend.dto;

import lombok.Data;

@Data
public class CreateLessonDto {
    private String name;
    private Integer lessonIndex;
    private Long courseId;
}
