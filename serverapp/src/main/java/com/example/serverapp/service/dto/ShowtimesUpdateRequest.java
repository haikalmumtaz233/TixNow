package com.example.serverapp.service.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
public class ShowtimesUpdateRequest {
    private LocalDate scheduleDate;
    private LocalTime scheduleTime;
    private BigDecimal price;
}
