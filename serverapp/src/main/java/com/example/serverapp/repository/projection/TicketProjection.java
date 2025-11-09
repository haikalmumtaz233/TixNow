package com.example.serverapp.repository.projection;

import java.math.BigDecimal;

public interface TicketProjection {
    Long getBookingId();

    String getCode();

    Long getMovieId();

    String getTitle();

    String getPoster();

    String getScheduleDate();

    String getScheduleTime();

    String getStudioName();

    BigDecimal getTotal();

    String getSeatCodes();
}
