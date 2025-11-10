package com.tixnow.clientApp.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class UserBookingView {
    private Long bookingId;
    private String code;
    private Long movieId;
    private String title;
    private String scheduleDate;
    private String scheduleTime;
    private String studioName;
    private BigDecimal total;
    private List<String> seatCodes;
}
