// ===== src/main/java/com/tixnow/clientApp/dto/BookingPendingDto.java
package com.tixnow.clientApp.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
public class BookingPendingDto {
    private Long bookingId;
    private String code;
    private Long movieId;
    private Long scheduleId;
    private List<String> seatCodes;
    private BigDecimal total;
}
