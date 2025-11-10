package com.tixnow.clientApp.services;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Map;

@Service
public class SeatsApiService {

    private final RestClient restClient;

    public SeatsApiService(RestClient restClient) {
        this.restClient = restClient;
    }

    public List<Map<String, Object>> list() {
        return restClient.get()
                .uri("/admin/seats")
                .retrieve()
                .body(new ParameterizedTypeReference<List<Map<String, Object>>>() {
                });
    }
}
