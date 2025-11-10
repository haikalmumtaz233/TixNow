package com.tixnow.clientApp.dto;

import java.math.BigDecimal;
import java.util.List;
import lombok.Data;

@Data
public class UserBookingDto {
    private Long bookingId;
    private String code;
    private Long movieId;
    private String title;
    private String posterUrl;
    private String studio;
    private String date;
    private String time;
    private List<String> seatCodes;
    private BigDecimal total;
}
