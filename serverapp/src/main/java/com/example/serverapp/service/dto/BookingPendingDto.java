package com.example.serverapp.service.dto;

// ===== DTO

import java.math.BigDecimal;
import java.util.List;

public class BookingPendingDto {
    private Long bookingId;
    private String bookingCode;
    private Long scheduleId;
    private List<String> seats;
    private BigDecimal amount;

    public BookingPendingDto() {
    }

    public BookingPendingDto(Long bookingId, String bookingCode, Long scheduleId, List<String> seats,
            BigDecimal amount) {
        this.bookingId = bookingId;
        this.bookingCode = bookingCode;
        this.scheduleId = scheduleId;
        this.seats = seats;
        this.amount = amount;
    }

    public Long getBookingId() {
        return bookingId;
    }

    public void setBookingId(Long bookingId) {
        this.bookingId = bookingId;
    }

    public String getBookingCode() {
        return bookingCode;
    }

    public void setBookingCode(String bookingCode) {
        this.bookingCode = bookingCode;
    }

    public Long getScheduleId() {
        return scheduleId;
    }

    public void setScheduleId(Long scheduleId) {
        this.scheduleId = scheduleId;
    }

    public List<String> getSeats() {
        return seats;
    }

    public void setSeats(List<String> seats) {
        this.seats = seats;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
}
