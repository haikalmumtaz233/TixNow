package com.tixnow.clientApp.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonSetter;
import com.fasterxml.jackson.annotation.Nulls;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class ShowtimesByDateDto {
    private Long studioId;
    private String studioName;

    @JsonAlias({ "slots", "times" })
    @JsonSetter(nulls = Nulls.AS_EMPTY)
    private List<ShowtimeSlotDto> slots = new ArrayList<>();
}
