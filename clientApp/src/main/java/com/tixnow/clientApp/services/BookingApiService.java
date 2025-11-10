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
        return withCookie(
                restClient.get().uri("/api/bookings/me"),
                session).retrieve().body(new ParameterizedTypeReference<List<Map<String, Object>>>() {
                });
    }

    public Map<String, Object> findMineById(Long bookingId, HttpSession session) {
        List<Map<String, Object>> rows = listMine(session);
        if (rows == null)
            return Collections.emptyMap();
        for (Map<String, Object> r : rows) {
            if (String.valueOf(r.get("bookingId")).equals(String.valueOf(bookingId))) {
                return r;
            }
        }
        return Collections.emptyMap();
    }

    public List<Map<String, Object>> adminListAll() {
        return restClient.get()
                .uri(baseUrl + "/admin/bookings")
                .retrieve()
                .body(new ParameterizedTypeReference<List<Map<String, Object>>>() {
                });
    }

    public List<Map<String, Object>> adminListUsers() {
        return restClient.get()
                .uri(baseUrl + "/admin/users")
                .retrieve()
                .body(new ParameterizedTypeReference<List<Map<String, Object>>>() {
                });
    }
}
