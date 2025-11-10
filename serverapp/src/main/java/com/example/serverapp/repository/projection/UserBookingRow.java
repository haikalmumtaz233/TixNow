package com.example.serverapp.repository.projection;

import java.math.BigDecimal;

public interface UserBookingRow {
    Long getBookingId();

    String getCode();

    Long getMovieId();

    String getTitle();

    String getScheduleDate();

    String getScheduleTime();

    String getStudioName();

    BigDecimal getTotal();

    String getSeatCodes();
}
