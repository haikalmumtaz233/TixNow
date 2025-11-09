package com.example.serverapp.service.dto;

// ===== DTO

public class TicketDto {
    private String ticketCode;
    private String qrPayload;

    public TicketDto() {
    }

    public TicketDto(String ticketCode, String qrPayload) {
        this.ticketCode = ticketCode;
        this.qrPayload = qrPayload;
    }

    public String getTicketCode() {
        return ticketCode;
    }

    public void setTicketCode(String ticketCode) {
        this.ticketCode = ticketCode;
    }

    public String getQrPayload() {
        return qrPayload;
    }

    public void setQrPayload(String qrPayload) {
        this.qrPayload = qrPayload;
    }
}
