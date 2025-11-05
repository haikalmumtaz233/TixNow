package com.example.serverapp.service.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;

@Getter
@Setter
public class PaymentsUpdateRequest {
    private String paymentMethod;
    private BigDecimal paymentAmount;
    private String paymentStatus;
    private Instant paidAt;
}
