package com.example.serverapp.service.dto;

// ===== DTO

import java.util.List;

public class SeatMapDto {
    private Long studioId;
    private Long scheduleId;
    private List<SeatDto> seats;

    public SeatMapDto() {
    }

    public SeatMapDto(Long studioId, Long scheduleId, List<SeatDto> seats) {
        this.studioId = studioId;
        this.scheduleId = scheduleId;
        this.seats = seats;
    }

    public Long getStudioId() {
        return studioId;
    }

    public void setStudioId(Long studioId) {
        this.studioId = studioId;
    }

    public Long getScheduleId() {
        return scheduleId;
    }

    public void setScheduleId(Long scheduleId) {
        this.scheduleId = scheduleId;
    }

    public List<SeatDto> getSeats() {
        return seats;
    }

    public void setSeats(List<SeatDto> seats) {
        this.seats = seats;
    }
}
