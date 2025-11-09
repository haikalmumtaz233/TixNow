// ===== src/main/java/com/tixnow/clientApp/services/BookingApiService.java
package com.tixnow.clientApp.services;

import com.tixnow.clientApp.dto.BookingPendingDto;
import com.tixnow.clientApp.dto.CreateBookingRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class BookingApiService {

    // ===== Fields
    private final RestClient restClient;
    private final String baseUrl;

    // ===== Ctor
    public BookingApiService(RestClient restClient, @Value("${backend.api.base-url}") String baseUrl) {
        this.restClient = restClient;
        this.baseUrl = baseUrl;
    }

    // ===== Create Booking
    public BookingPendingDto createBooking(CreateBookingRequest req) {
        return restClient.post()
                .uri(baseUrl + "/api/bookings")
                .contentType(MediaType.APPLICATION_JSON)
                .body(req)
                .retrieve()
                .body(BookingPendingDto.class);
    }
}
