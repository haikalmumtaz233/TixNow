package com.example.serverapp.service.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
public class MovieDto {
    private Long movieId;
    private Long scheduleId;
    private String movieName;
    private String movieGenre;
    private Integer movieDuration;
    private String movieDescription;
    private String moviePoster;

    private BigDecimal price;
    private LocalDate scheduleDate;
    private LocalTime scheduleTime;
}
