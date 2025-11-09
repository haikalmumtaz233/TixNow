package com.tixnow.clientApp.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class StudioCreateRequest {
    @JsonProperty("studio_name")
    private String studioName;
}
