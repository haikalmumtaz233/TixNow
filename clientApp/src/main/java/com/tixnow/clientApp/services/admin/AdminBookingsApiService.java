package com.tixnow.clientApp.services.admin;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.Collections;
import java.util.List;
import java.util.Map;

@Service
public class AdminBookingsApiService {
    private final RestClient client;

    public AdminBookingsApiService(RestClient client) {
        this.client = client;
    }

    public List<Map<String, Object>> list() {
        try {
            return client.get().uri("/admin/bookings").retrieve()
                    .body(new ParameterizedTypeReference<List<Map<String, Object>>>() {
                    });
        } catch (Exception e) {
            return Collections.emptyList();
        }
    }
}
