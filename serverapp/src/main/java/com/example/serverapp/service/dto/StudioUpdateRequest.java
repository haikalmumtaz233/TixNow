package com.example.serverapp.service.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StudioUpdateRequest {
    private Long seatId;
    private String studioName;
}
