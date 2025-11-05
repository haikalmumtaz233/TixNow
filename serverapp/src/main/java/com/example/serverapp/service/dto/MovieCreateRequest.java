package com.example.serverapp.service.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MovieCreateRequest {
    @NotNull
    private Long scheduleId;
    @NotBlank
    private String movieName;
    private String movieGenre;
    private Integer movieDuration;
    private String movieDescription;
    private String moviePoster;
}
