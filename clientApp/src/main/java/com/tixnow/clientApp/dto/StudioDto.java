package com.tixnow.clientApp.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class StudioDto {
    @JsonProperty("studio_id")
    private Long studioId;

    @JsonProperty("studio_name")
    private String studioName;
}
