package com.example.serverapp.service.dto;

// ===== DTO

import java.util.List;

public class CreateBookingRequest {
    private Long scheduleId;
    private List<Long> seatIds;
    private String paymentMethod;

    public CreateBookingRequest() {
    }

    public CreateBookingRequest(Long scheduleId, List<Long> seatIds, String paymentMethod) {
        this.scheduleId = scheduleId;
        this.seatIds = seatIds;
        this.paymentMethod = paymentMethod;
    }

    public Long getScheduleId() {
        return scheduleId;
    }

    public void setScheduleId(Long scheduleId) {
        this.scheduleId = scheduleId;
    }

    public List<Long> getSeatIds() {
        return seatIds;
    }

    public void setSeatIds(List<Long> seatIds) {
        this.seatIds = seatIds;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }
}
