package com.tixnow.clientApp.services;

import com.tixnow.clientApp.dto.ShowtimesByDateDto;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.time.LocalDate;
import java.util.*;

@Service
public class ShowtimesApiService {

    private final RestClient client;

    public ShowtimesApiService(RestClient builder) {
        this.client = builder;
    }

    // ===== existing: byMovie & date
    public List<ShowtimesByDateDto> byMovieAndDate(Long movieId, LocalDate date) {
        ShowtimesByDateDto[] body = client.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/api/movies/{id}/showtimes")
                        .queryParam("date", date.toString())
                        .build(movieId))
                .retrieve()
                .body(ShowtimesByDateDto[].class);
        return body == null ? List.of() : Arrays.asList(body);
    }

    // ===== NEW: admin flat list for metadata lookup (hindari lazy-entity JSON)
    @SuppressWarnings("unchecked")
    public List<Map<String, Object>> listAllFlat() {
        Map<String, Object>[] body = client.get()
                .uri("/admin/showtimes")
                .retrieve()
                .body(Map[].class);
        return body == null ? List.of() : Arrays.asList(body);
    }
}
