package com.example.serverapp.payload;

import lombok.*;
import java.math.BigDecimal;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookingResponse {
    private String code;
    private Long scheduleId;
    private List<String> seats;
    private BigDecimal total;
    private String movieTitle;
    private String posterUrl;
}
