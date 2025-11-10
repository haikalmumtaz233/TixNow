package com.example.serverapp.service.dto;

// ===== DTO

import java.util.List;

public class ShowtimesByDateDto {
    private Long studioId;
    private String studioName;
    private List<ShowtimeSlotDto> times;

    public ShowtimesByDateDto() {
    }

    public ShowtimesByDateDto(Long studioId, String studioName, List<ShowtimeSlotDto> times) {
        this.studioId = studioId;
        this.studioName = studioName;
        this.times = times;
    }

    public Long getStudioId() {
        return studioId;
    }

    public void setStudioId(Long studioId) {
        this.studioId = studioId;
    }

    public String getStudioName() {
        return studioName;
    }

    public void setStudioName(String studioName) {
        this.studioName = studioName;
    }

    public List<ShowtimeSlotDto> getTimes() {
        return times;
    }

    public void setTimes(List<ShowtimeSlotDto> times) {
        this.times = times;
    }
}
