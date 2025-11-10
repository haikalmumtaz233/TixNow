package com.tixnow.clientApp.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TicketView {
    private Long bookingId;
    private String code;
    private Long movieId;
    private String title;
    private String poster;
    private String studioName;
    private String startIso;
    private String datetimeLabel;
    private int seatCount;
    private String seats;
    private String priceStr;
    private String status;
    private String cinema;
    private String age;
}
