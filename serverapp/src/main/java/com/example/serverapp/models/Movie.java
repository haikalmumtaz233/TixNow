package com.example.serverapp.models;

import jakarta.persistence.*;
import lombok.*;
import java.io.Serializable;

@Entity
@Table(name = "movie")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Movie implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @EqualsAndHashCode.Include
    private Long movie_id;

    @Column(length = 100)
    private String movie_genre;

    private Integer movie_duration;

    @Column(nullable = false, length = 200)
    private String movie_name;

    @Column(columnDefinition = "TEXT")
    private String movie_description;

    @Column(length = 255)
    private String movie_poster;

    @Column(length = 12, nullable = false)
    private String movie_age_rating;

    @Column(length = 128, nullable = false)
    private String movie_director;
}
