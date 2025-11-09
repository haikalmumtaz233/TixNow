package com.tixnow.clientApp.services;

import com.tixnow.clientApp.dto.BookingPendingDto;
import com.tixnow.clientApp.dto.CreateBookingRequest;
import com.tixnow.clientApp.dto.TicketView;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class BookingApiService {

    private final RestClient restClient;

    @Value("${backend.api.base-url}")
    private String baseUrl;

    private RestClient.RequestHeadersSpec<?> withCookie(RestClient.RequestHeadersSpec<?> spec, HttpSession session) {
        Object jsid = session.getAttribute("BE_JSESSIONID");
        if (jsid == null)
            jsid = session.getAttribute("JSESSIONID");
        if (jsid != null)
            return spec.header(HttpHeaders.COOKIE, "JSESSIONID=" + jsid);
        return spec;
    }

    public BookingPendingDto createBooking(CreateBookingRequest req, HttpSession session) {
        return withCookie(restClient.post()
                .uri(baseUrl + "/api/bookings")
                .contentType(MediaType.APPLICATION_JSON)
                .body(req), session)
                .retrieve()
                .body(BookingPendingDto.class);
    }

    public List<Map<String, Object>> listMine(HttpSession session) {
        String jsid = (String) session.getAttribute("BE_JSESSIONID");
        return restClient.get()
                .uri("/api/bookings/me")
                .header(HttpHeaders.COOKIE, jsid != null ? "JSESSIONID=" + jsid : "")
                .retrieve()
                .body(new ParameterizedTypeReference<List<Map<String, Object>>>() {
                });
    }
}
