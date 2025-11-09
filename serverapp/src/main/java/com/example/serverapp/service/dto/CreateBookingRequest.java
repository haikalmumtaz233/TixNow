// ===== DTO: CreateBookingRequest
package com.example.serverapp.service.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class CreateBookingRequest {
    private Long scheduleId;
    private List<Long> seatIds;
    private BigDecimal totalAmount;
}
