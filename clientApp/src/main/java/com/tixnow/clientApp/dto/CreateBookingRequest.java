// ===== src/main/java/com/tixnow/clientApp/dto/CreateBookingRequest.java
package com.tixnow.clientApp.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class CreateBookingRequest {
    private Long scheduleId;
    private List<Long> seatIds;
}
