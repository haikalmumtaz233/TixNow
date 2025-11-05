package com.example.serverapp.service.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookingDto {
    private Long bookingId;
    private Long userId;
    private Long movieId;
    private Long studioId;
    private String ticketCode;
    private Integer bookCount;
}
