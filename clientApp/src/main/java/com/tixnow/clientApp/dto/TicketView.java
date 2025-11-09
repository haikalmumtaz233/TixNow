package com.tixnow.clientApp.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class TicketView {
    private Long bookingId;
    private String code;
    private Long movieId;
    private String title;
    private String scheduleDate;
    private String scheduleTime;
    private String studioName;
    private BigDecimal total;
    private String seatCodes;

    public String getStartIso() {
        String d = scheduleDate == null ? "" : scheduleDate.trim();
        String t = scheduleTime == null ? "00:00" : scheduleTime.trim().replace('.', ':');
        if (t.length() == 4)
            t = "0" + t;
        if (t.length() == 5)
            t = t + ":00";
        return d + "T" + t;
    }
}
