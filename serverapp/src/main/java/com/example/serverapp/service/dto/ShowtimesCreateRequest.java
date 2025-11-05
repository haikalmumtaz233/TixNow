package com.example.serverapp.service.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
public class ShowtimesCreateRequest {
    @NotNull
    private LocalDate scheduleDate;
    @NotNull
    private LocalTime scheduleTime;
    @NotNull
    private BigDecimal price;
}
