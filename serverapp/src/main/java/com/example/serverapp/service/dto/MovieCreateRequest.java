package com.example.serverapp.service.dto;

// import java.util.Set;

// ===== DTO

public class MovieCreateRequest {
    private String movie_name;
    private String movie_genre;
    private Integer movie_duration;
    private String movie_description;
    private String movie_poster;
    private String movie_age_rating;
    private String movie_director;

    public String getMovie_name() {
        return movie_name;
    }

    public void setMovie_name(String movie_name) {
        this.movie_name = movie_name;
    }

    public String getMovie_genre() {
        return movie_genre;
    }

    public void setMovie_genre(String movie_genre) {
        this.movie_genre = movie_genre;
    }

    public Integer getMovie_duration() {
        return movie_duration;
    }

    public void setMovie_duration(Integer movie_duration) {
        this.movie_duration = movie_duration;
    }

    public String getMovie_description() {
        return movie_description;
    }

    public void setMovie_description(String movie_description) {
        this.movie_description = movie_description;
    }

    public String getMovie_poster() {
        return movie_poster;
    }

    public void setMovie_poster(String movie_poster) {
        this.movie_poster = movie_poster;
    }

    public String getMovie_age_rating() {
        return movie_age_rating;
    }

    public void setMovie_age_rating(String movie_age_rating) {
        this.movie_age_rating = movie_age_rating;
    }

    public String getMovie_director() {
        return movie_director;
    }

    public void setMovie_director(String movie_director) {
        this.movie_director = movie_director;
    }
}
