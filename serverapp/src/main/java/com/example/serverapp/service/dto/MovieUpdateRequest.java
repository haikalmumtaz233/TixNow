package com.example.serverapp.service.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MovieUpdateRequest {
    private Long scheduleId;
    private String movieName;
    private String movieGenre;
    private Integer movieDuration;
    private String movieDescription;
    private String moviePoster;
}
