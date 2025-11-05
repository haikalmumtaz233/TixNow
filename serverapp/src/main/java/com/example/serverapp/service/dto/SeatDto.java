package com.example.serverapp.service.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SeatDto {
    private Long seatId;
    private Integer colNumber;
    private String seatLabel;
    private String seatStatus;
}
