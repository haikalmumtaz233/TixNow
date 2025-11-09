package com.tixnow.clientApp.services;

import com.tixnow.clientApp.dto.ShowtimesByDateDto;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;

@Service
public class ShowtimesApiService {
    private final org.springframework.web.client.RestClient client;

    public ShowtimesApiService(org.springframework.web.client.RestClient.Builder builder) {
        this.client = builder.baseUrl("http://localhost:8080").build();
    }

    public List<ShowtimesByDateDto> byMovieAndDate(Long movieId, LocalDate date) {
        List<ShowtimesByDateDto> body = client.get()
                .uri("/api/movies/{id}/showtimes?date={d}", movieId, date)
                .retrieve()
                .body(new ParameterizedTypeReference<List<ShowtimesByDateDto>>() {
                });
        return body == null ? Collections.emptyList() : body;
    }
}
