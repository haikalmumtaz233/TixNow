package com.tixnow.clientApp.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ShowtimesCreateRequest {
    @JsonProperty("movie_id")
    private Long movieId;

    @JsonProperty("studio_id")
    private Long studioId;

    @JsonProperty("schedule_date")
    private String scheduleDate;

    @JsonProperty("schedule_time")
    private String scheduleTime;

    private BigDecimal price;
}
