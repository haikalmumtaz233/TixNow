package com.tixnow.clientApp.services;

import com.tixnow.clientApp.dto.BookingPendingDto;
import com.tixnow.clientApp.dto.CreateBookingRequest;
import com.tixnow.clientApp.dto.TicketView;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@Service
public class BookingApiService {

    private final RestClient restClient;
    private final String baseUrl;

    public BookingApiService(RestClient restClient, @Value("${backend.api.base-url}") String baseUrl) {
        this.restClient = restClient;
        this.baseUrl = baseUrl;
    }

    private RestClient.RequestHeadersSpec<?> withSession(RestClient.RequestHeadersSpec<?> spec, HttpSession session) {
        Object jsid = session.getAttribute("BE_JSESSIONID");
        if (jsid == null)
            jsid = session.getAttribute("JSESSIONID");
        if (jsid != null)
            return spec.header(HttpHeaders.COOKIE, "JSESSIONID=" + jsid);
        return spec;
    }

    public BookingPendingDto createBooking(CreateBookingRequest req, HttpSession session) {
        return withSession(restClient.post()
                .uri(baseUrl + "/api/bookings")
                .contentType(MediaType.APPLICATION_JSON)
                .body(req), session)
                .retrieve()
                .body(BookingPendingDto.class);
    }

    public List<TicketView> listMine(HttpSession session) {
        TicketView[] body = withSession(restClient.get()
                .uri(baseUrl + "/api/bookings/me"), session)
                .retrieve()
                .body(TicketView[].class);
        return body == null ? Collections.emptyList() : Arrays.asList(body);
    }
}
