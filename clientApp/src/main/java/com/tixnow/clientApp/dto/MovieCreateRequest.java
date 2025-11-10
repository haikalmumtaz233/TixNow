package com.tixnow.clientApp.dto;

// ===== DTO

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class MovieCreateRequest {
    @JsonProperty("movie_name")
    private String movieName;

    @JsonProperty("movie_genre")
    private String movieGenre;

    @JsonProperty("movie_duration")
    private Integer movieDuration;

    @JsonProperty("movie_description")
    private String movieDescription;

    @JsonProperty("movie_poster")
    private String moviePoster;

    @JsonProperty("movie_age_rating")
    private String movieAgeRating;

    @JsonProperty("movie_director")
    private String movieDirector;
}
