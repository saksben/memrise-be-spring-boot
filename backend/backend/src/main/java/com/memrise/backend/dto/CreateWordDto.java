package com.memrise.backend.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CreateWordDto {
    private String name;
    private String translation;
    private String literal;
    private String pronunciation;
    private String partOfSpeech;
    private String gender;
    private String mems;
    private Integer progress;
    private Boolean isDifficult;
    private Boolean isIgnored;
    private LocalDateTime timeTilReview;
    private Long lessonId;
}
