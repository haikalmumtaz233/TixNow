package com.example.serverapp.service.dto;

// ===== DTO

import java.math.BigDecimal;
import java.util.List;

public class BookingConfirmedDto {
    private String bookingCode;
    private Long scheduleId;
    private List<TicketDto> tickets;
    private BigDecimal total;

    public BookingConfirmedDto() {
    }

    public BookingConfirmedDto(String bookingCode, Long scheduleId, List<TicketDto> tickets, BigDecimal total) {
        this.bookingCode = bookingCode;
        this.scheduleId = scheduleId;
        this.tickets = tickets;
        this.total = total;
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

    public List<TicketDto> getTickets() {
        return tickets;
    }

    public void setTickets(List<TicketDto> tickets) {
        this.tickets = tickets;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }
}
