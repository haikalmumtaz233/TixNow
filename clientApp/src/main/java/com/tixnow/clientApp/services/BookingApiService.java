// ===== src/main/java/com/tixnow/clientApp/services/BookingApiService.java
package com.tixnow.clientApp.services;

import com.tixnow.clientApp.dto.BookingPendingDto;
import com.tixnow.clientApp.dto.CreateBookingRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class BookingApiService {

    private final RestClient restClient;
    private final String baseUrl;

    public BookingApiService(RestClient restClient, @Value("${backend.api.base-url}") String baseUrl) {
        this.restClient = restClient;
        this.baseUrl = baseUrl;
    }

    private RestClient.RequestHeadersSpec<?> withSessionCookie(RestClient.RequestHeadersSpec<?> spec,
            HttpSession session) {
        Object jsid = session.getAttribute("BE_JSESSIONID");
        if (jsid == null)
            jsid = session.getAttribute("JSESSIONID");
        return (jsid != null) ? spec.header(HttpHeaders.COOKIE, "JSESSIONID=" + jsid) : spec;
    }

    public BookingPendingDto createBooking(CreateBookingRequest req, HttpSession session) {
        return withSessionCookie(
                restClient.post()
                        .uri(baseUrl + "/api/bookings")
                        .contentType(MediaType.APPLICATION_JSON)
                        .body(req),
                session)
                .retrieve()
                .body(BookingPendingDto.class);
    }
}
