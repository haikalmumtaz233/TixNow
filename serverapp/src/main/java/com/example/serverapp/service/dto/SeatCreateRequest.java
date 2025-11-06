package com.example.serverapp.service.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SeatCreateRequest {
    @NotNull
    private Integer colNumber;
    @NotBlank
    private String seatLabel;
    @NotBlank
    private String seatStatus;
}
