package com.tixnow.clientApp.services;

import com.tixnow.clientApp.dto.MovieDto;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;

@Service
public class MoviesApiService {

    // ===== Client
    private final RestClient client;

    public MoviesApiService(RestClient client) {
        this.client = client;
    }

    // ===== Public API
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

    public void adminCreate(Map<String, Object> payload, HttpSession session) {
        client.post()
                .uri("/admin/movies")
                .contentType(MediaType.APPLICATION_JSON)
                .header("Cookie", normalizeCookie(session))
                .body(payload)
                .retrieve()
                .toBodilessEntity();
    }

    public void adminUpdate(Long id, Map<String, Object> payload, HttpSession session) {
        client.put()
                .uri("/admin/movies/{id}", id)
                .contentType(MediaType.APPLICATION_JSON)
                .header("Cookie", normalizeCookie(session))
                .body(payload)
                .retrieve()
                .toBodilessEntity();
    }

    public void adminDelete(Long id, HttpSession session) {
        client.delete()
                .uri("/admin/movies/{id}", id)
                .header("Cookie", normalizeCookie(session))
                .retrieve()
                .toBodilessEntity();
    }

    // ===== Helpers
    private String normalizeCookie(HttpSession session) {
        Object raw = session == null ? null : session.getAttribute("BE_JSESSIONID");
        String v = raw == null ? "" : String.valueOf(raw).trim();
        if (v.isEmpty())
            return "";
        if (v.contains(";"))
            v = v.substring(0, v.indexOf(';'));
        if (!v.toUpperCase().startsWith("JSESSIONID="))
            v = "JSESSIONID=" + v;
        return v;
    }
}
