package com.tixnow.clientApp.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class ShowtimeSlotDto {
    @JsonAlias({ "scheduleId", "schedule_id", "id" })
    private Long scheduleId;

    // tambahkan "scheduleTime"
    @JsonAlias({ "time", "schedule_time", "scheduleTime" })
    private String time;

    @JsonAlias({ "price" })
    private BigDecimal price;
}
