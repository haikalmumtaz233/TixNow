// ===== DTO
package com.tixnow.clientApp.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class MovieDto {

    // ===== Fields
    @JsonAlias({ "id", "movie_id" })
    private Long id;

    @JsonAlias({ "title", "movie_title", "name", "movie_name" })
    private String title;

    @JsonAlias({ "genre", "movie_genre" })
    private String genre;

    @JsonAlias({ "duration", "duration_minutes", "durationMinutes", "movie_duration" })
    private Integer duration;

    @JsonAlias({ "director", "sutradara", "movie_director" })
    private String director;

    @JsonAlias({ "ageRating", "age_rating", "rating_usia", "ratingUsia", "movie_age_rating" })
    private String ageRating;

    @JsonAlias({ "posterUrl", "poster_url", "poster", "imageUrl", "movie_poster" })
    private String posterUrl;

    @JsonAlias({ "synopsis", "description", "sinopsis", "movie_description" })
    private String synopsis;

    // ===== Adapter methods
    public Long getMovieId() {
        return id;
    }

    public String getMovieTitle() {
        return title;
    }

    public String getMovieGenre() {
        return genre;
    }

    public Integer getMovieDuration() {
        return duration;
    }

    public String getMovieDirector() {
        return director;
    }

    public String getRatingUsia() {
        return ageRating;
    }

    public String getSinopsis() {
        return synopsis;
    }

    // ===== Poster normalization
    public String getMoviePoster() {
        if (posterUrl == null || posterUrl.isBlank())
            return null;
        String p = posterUrl.trim();
        if (p.startsWith("http"))
            return p;

        if (p.startsWith("/"))
            p = p.substring(1);
        if (p.startsWith("img/"))
            p = p.substring(4);
        if (p.startsWith("posters/"))
            p = "poster/" + p.substring("posters/".length());
        if (!p.contains("/"))
            p = "poster/" + p;

        return p;
    }
}
