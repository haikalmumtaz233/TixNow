package com.tixnow.clientApp.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class ShowtimesGroupDto {
    @JsonProperty("studio_id")
    private Long studioId;

    @JsonProperty("studio_name")
    private String studioName;

    private List<ShowtimeSlotDto> slots;
}
