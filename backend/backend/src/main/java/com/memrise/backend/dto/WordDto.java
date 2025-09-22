package com.memrise.backend.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class WordDto {
    private Long id;
    private String name;
    private String translation;
    private String literal;
    private String pronunciation;
    private String partOfSpeech;
    private String gender;
    private String mems;
    private int progress;
    private boolean isDifficult;
    private boolean isIgnored;
    private LocalDateTime timeTilReview;
}