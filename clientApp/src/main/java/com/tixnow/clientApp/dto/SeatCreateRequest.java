package com.tixnow.clientApp.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SeatCreateRequest {
    private Long studioId;
    private String seatLabel;
    private Integer colNumber;

    @Builder.Default
    private Boolean isDisabled = false;
}
