package com.memrise.backend.dto;

import lombok.Data;

@Data
public class CreateUserDto {
    private String firstName;
    private String lastName;
    private Integer points;
    private String username;
    private String password;
    private Integer toLearnPer;
    private Integer toReviewPer;
    private Integer toSpeedPer;
    private Integer toDifficultPer;
}
