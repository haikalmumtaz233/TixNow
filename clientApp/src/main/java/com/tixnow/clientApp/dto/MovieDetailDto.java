package com.tixnow.clientApp.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import lombok.Data;

@Data
public class MovieDetailDto {
    @JsonAlias({ "id", "movie_id" })
    private Long movieId;

    @JsonAlias({ "title", "name", "movie_name" })
    private String movieName;

    @JsonAlias({ "genre", "movie_genre" })
    private String movieGenre;

    @JsonAlias({ "duration", "movie_duration" })
    private Integer movieDuration;

    @JsonAlias({ "description", "movie_description", "synopsis" })
    private String movieDescription;

    @JsonAlias({ "poster_url", "poster", "movie_poster" })
    private String moviePoster;

    @JsonAlias({ "age_rating", "movie_age_rating" })
    private String movieAgeRating;

    @JsonAlias({ "director", "movie_director" })
    private String movieDirector;
}
