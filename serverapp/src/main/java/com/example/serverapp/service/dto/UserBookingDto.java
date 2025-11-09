package com.example.serverapp.service.dto;

import com.example.serverapp.repository.projection.UserBookingRow;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

@Data
public class UserBookingDto {
    private Long bookingId;
    private String code;
    private Long movieId;
    private String title;
    private String scheduleDate;
    private String scheduleTime;
    private String studioName;
    private BigDecimal total;
    private List<String> seatCodes;

    public static UserBookingDto from(UserBookingRow r) {
        UserBookingDto d = new UserBookingDto();
        d.setBookingId(r.getBookingId());
        d.setCode(r.getCode());
        d.setMovieId(r.getMovieId());
        d.setTitle(r.getTitle());
        d.setScheduleDate(r.getScheduleDate());
        d.setScheduleTime(r.getScheduleTime());
        d.setStudioName(r.getStudioName());
        d.setTotal(r.getTotal());
        d.setSeatCodes((r.getSeatCodes() == null || r.getSeatCodes().isBlank())
                ? List.of()
                : Arrays.stream(r.getSeatCodes().split("\\s*,\\s*")).toList());
        return d;
    }
}
