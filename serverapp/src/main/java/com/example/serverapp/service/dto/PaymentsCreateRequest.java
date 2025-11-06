package com.example.serverapp.service.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;

@Getter
@Setter
public class PaymentsCreateRequest {
    @NotNull
    private Long bookingId;
    @NotBlank
    private String paymentMethod;
    @NotNull
    private BigDecimal paymentAmount;
    @NotBlank
    private String paymentStatus;
    private Instant paidAt;
}
