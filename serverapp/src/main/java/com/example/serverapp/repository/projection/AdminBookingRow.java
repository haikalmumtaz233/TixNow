package com.example.serverapp.repository.projection;

import java.math.BigDecimal;

public interface AdminBookingRow {
    Long getBookingId();

    String getCode();

    Long getMovieId();

    String getMovieName();

    String getStudioName();

    String getScheduleDate(); // yyyy-MM-dd

    String getScheduleTime(); // HH:mm

    BigDecimal getTotal();

    Integer getSeatCount();
}
