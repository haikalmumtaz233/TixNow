package com.tixnow.clientApp.services;

import com.tixnow.clientApp.dto.MovieDto;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@Service
public class MoviesApiService {

    private final RestClient client;

    public MoviesApiService(RestClient client) {
        this.client = client;
    }

    public List<MovieDto> list() {
        MovieDto[] body = client.get()
                .uri("/api/movies")
                .retrieve()
                .body(MovieDto[].class);
        return body == null ? Collections.emptyList() : Arrays.asList(body);
    }

    public List<MovieDto> findAll() {
        return list();
    }

    public MovieDto detail(Long id) {
        MovieDto body = client.get()
                .uri("/api/movies/{id}", id)
                .retrieve()
                .body(MovieDto.class);
        return body == null ? new MovieDto() : body;
    }
}
