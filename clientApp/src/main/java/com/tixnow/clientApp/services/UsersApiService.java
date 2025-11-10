package com.tixnow.clientApp.services;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Map;

@Service
public class UsersApiService {

    private final RestClient client;

    public UsersApiService(RestClient client) {
        this.client = client;
    }

    public List<Map<String, Object>> listAll() {
        return client.get()
                .uri("/admin/users")
                .retrieve()
                .body(new ParameterizedTypeReference<List<Map<String, Object>>>() {
                });
    }
}
