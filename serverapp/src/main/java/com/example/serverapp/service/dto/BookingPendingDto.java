// ===== DTO: BookingPendingDto
package com.example.serverapp.service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
@AllArgsConstructor
public class BookingPendingDto {
    private Long bookingId;
    private String code;
    private Long movieId;
    private Long scheduleId;
    private List<String> seats;
    private BigDecimal total;
}
