package com.example.serverapp.service.dto;

// ===== DTO

public class SeatDto {
    private Long seatId;
    private String seatLabel;
    private Integer colNumber;
    private String status;

    public SeatDto() {
    }

    public SeatDto(Long seatId, String seatLabel, Integer colNumber, String status) {
        this.seatId = seatId;
        this.seatLabel = seatLabel;
        this.colNumber = colNumber;
        this.status = status;
    }

    public Long getSeatId() {
        return seatId;
    }

    public void setSeatId(Long seatId) {
        this.seatId = seatId;
    }

    public String getSeatLabel() {
        return seatLabel;
    }

    public void setSeatLabel(String seatLabel) {
        this.seatLabel = seatLabel;
    }

    public Integer getColNumber() {
        return colNumber;
    }

    public void setColNumber(Integer colNumber) {
        this.colNumber = colNumber;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
