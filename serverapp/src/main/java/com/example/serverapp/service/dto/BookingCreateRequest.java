package com.example.serverapp.service.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookingCreateRequest {
    @NotNull
    private Long userId;
    @NotNull
    private Long movieId;
    @NotNull
    private Long studioId;
    @NotBlank
    private String ticketCode;
    @Min(1)
    private Integer bookCount;
}
