package com.example.serverapp.service.dto;

// ===== DTO

import java.math.BigDecimal;

public class ShowtimesCreateRequest {
    @com.fasterxml.jackson.annotation.JsonProperty("movie_id")
    private Long movieId;
    @com.fasterxml.jackson.annotation.JsonProperty("studio_id")
    private Long studioId;
    @com.fasterxml.jackson.annotation.JsonProperty("schedule_date")
    private String date;
    @com.fasterxml.jackson.annotation.JsonProperty("schedule_time")
    private String time;
    private java.math.BigDecimal price;

    public Long getMovieId() {
        return movieId;
    }

    public void setMovieId(Long movieId) {
        this.movieId = movieId;
    }

    public Long getStudioId() {
        return studioId;
    }

    public void setStudioId(Long studioId) {
        this.studioId = studioId;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }
}
