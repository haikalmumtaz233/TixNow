package com.tixnow.clientApp.services;

import com.tixnow.clientApp.dto.BookingPendingDto;
import com.tixnow.clientApp.dto.CreateBookingRequest;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class BookingApiService {

    private final RestClient restClient;

    private RestClient.RequestHeadersSpec<?> withBeCookie(RestClient.RequestHeadersSpec<?> spec, HttpSession session) {
        Object jsid = session.getAttribute("BE_JSESSIONID");
        if (jsid == null)
            jsid = session.getAttribute("JSESSIONID");
        if (jsid != null) {
            String cookie = String.valueOf(jsid);
            String upper = cookie.toUpperCase();
            if (!upper.contains("JSESSIONID="))
                cookie = "JSESSIONID=" + cookie;
            return spec.header(HttpHeaders.COOKIE, cookie);
        }
        return spec;
    }

    public BookingPendingDto createBooking(CreateBookingRequest req, HttpSession session) {
        return withBeCookie(restClient.post()
                .uri("/api/bookings")
                .contentType(MediaType.APPLICATION_JSON)
                .body(req), session)
                .retrieve()
                .body(BookingPendingDto.class);
    }

    public List<Map<String, Object>> listMine(HttpSession session) {
        return withBeCookie(restClient.get()
                .uri("/api/bookings/me"), session)
                .retrieve()
                .body(new ParameterizedTypeReference<List<Map<String, Object>>>() {
                });
    }

    public List<Map<String, Object>> listAllAdmin(HttpSession session) {
        return withBeCookie(restClient.get()
                .uri("/admin/bookings"), session)
                .retrieve()
                .body(new ParameterizedTypeReference<List<Map<String, Object>>>() {
                });
    }

    public List<Map<String, Object>> adminList(HttpSession session) {
        return listAllAdmin(session);
    }
}
