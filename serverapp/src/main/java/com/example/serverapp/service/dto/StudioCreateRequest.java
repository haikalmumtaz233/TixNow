package com.example.serverapp.service.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StudioCreateRequest {
    @NotNull
    private Long seatId;
    @NotBlank
    private String studioName;
}
