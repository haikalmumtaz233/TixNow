package com.tixnow.clientApp.services;

import com.tixnow.clientApp.dto.ShowtimesByDateDto;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

@Service
public class ShowtimesApiService {

    private final RestClient client;

    public ShowtimesApiService(RestClient client) {
        this.client = client;
    }

    public List<ShowtimesByDateDto> byMovieAndDate(Long movieId, LocalDate date) {
        ShowtimesByDateDto[] body = client.get()
                .uri(uri -> uri.path("/api/movies/{id}/showtimes")
                        .queryParam("date", date.toString())
                        .build(movieId))
                .retrieve()
                .body(ShowtimesByDateDto[].class);
        return body == null ? List.of() : Arrays.asList(body);
    }

    public List<Map<String, Object>> listAllFlat() {
        Map<String, Object>[] body = client.get()
                .uri("/admin/showtimes")
                .retrieve()
                .body(Map[].class);
        return body == null ? List.of() : Arrays.asList(body);
    }

    public List<Map<String, Object>> adminListAllFlat() {
        return listAllFlat();
    }

    public Map<String, Object> create(Map<String, Object> req) {
        return client.post()
                .uri("/admin/showtimes")
                .contentType(MediaType.APPLICATION_JSON)
                .body(req)
                .retrieve()
                .body(new ParameterizedTypeReference<Map<String, Object>>() {
                });
    }

    public List<Map<String, Object>> createBulk(List<Map<String, Object>> reqs) {
        return client.post()
                .uri("/admin/showtimes/bulk")
                .contentType(MediaType.APPLICATION_JSON)
                .body(reqs)
                .retrieve()
                .body(new ParameterizedTypeReference<List<Map<String, Object>>>() {
                });
    }

    public Map<String, Object> update(Long scheduleId, Map<String, Object> req) {
        return client.put()
                .uri("/admin/showtimes/{id}", scheduleId)
                .contentType(MediaType.APPLICATION_JSON)
                .body(req)
                .retrieve()
                .body(new ParameterizedTypeReference<Map<String, Object>>() {
                });
    }

    public void delete(Long scheduleId) {
        client.delete()
                .uri("/admin/showtimes/{id}", scheduleId)
                .retrieve()
                .toBodilessEntity();
    }
}
