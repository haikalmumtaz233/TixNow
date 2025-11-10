package com.tixnow.clientApp.services;

import com.tixnow.clientApp.dto.StudioDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudioApiService {

    private final RestClient restClient;

    // ===== list
    public List<StudioDto> list() {
        return restClient.get()
                .uri("/admin/studios")
                .retrieve()
                .body(new org.springframework.core.ParameterizedTypeReference<List<StudioDto>>() {
                });
    }

    // ===== create
    public StudioDto create(StudioDto req) {
        return restClient.post()
                .uri("/admin/studios")
                .contentType(MediaType.APPLICATION_JSON)
                .body(req)
                .retrieve()
                .body(StudioDto.class);
    }

    // ===== bulk
    public List<StudioDto> createBulk(List<StudioDto> reqs) {
        return restClient.post()
                .uri("/admin/studios/bulk")
                .contentType(MediaType.APPLICATION_JSON)
                .body(reqs)
                .retrieve()
                .body(new org.springframework.core.ParameterizedTypeReference<List<StudioDto>>() {
                });
    }

    // ===== update
    public StudioDto update(Long id, StudioDto req) {
        return restClient.put()
                .uri("/admin/studios/{id}", id)
                .contentType(MediaType.APPLICATION_JSON)
                .body(req)
                .retrieve()
                .body(StudioDto.class);
    }

    // ===== delete
    public void delete(Long id) {
        restClient.delete()
                .uri("/admin/studios/{id}", id)
                .retrieve()
                .toBodilessEntity();
    }
}
