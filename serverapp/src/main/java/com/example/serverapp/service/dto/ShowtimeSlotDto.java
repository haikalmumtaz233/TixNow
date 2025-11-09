package com.example.serverapp.service.dto;

// ===== DTO

import java.math.BigDecimal;

public class ShowtimeSlotDto {
    private Long scheduleId;
    private String scheduleTime;
    private BigDecimal price;

    public ShowtimeSlotDto() {
    }

    public ShowtimeSlotDto(Long scheduleId, String scheduleTime, BigDecimal price) {
        this.scheduleId = scheduleId;
        this.scheduleTime = scheduleTime;
        this.price = price;
    }

    public Long getScheduleId() {
        return scheduleId;
    }

    public void setScheduleId(Long scheduleId) {
        this.scheduleId = scheduleId;
    }

    public String getScheduleTime() {
        return scheduleTime;
    }

    public void setScheduleTime(String scheduleTime) {
        this.scheduleTime = scheduleTime;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }
}
