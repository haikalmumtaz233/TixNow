package com.example.serverapp.service.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SeatUpdateRequest {
    private Integer colNumber;
    private String seatLabel;
    private String seatStatus;
}
