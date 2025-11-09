package com.example.serverapp.service.dto;

// ===== DTO

public class TicketVerifyDto {
    private boolean valid;
    private String message;

    public TicketVerifyDto() {
    }

    public TicketVerifyDto(boolean valid, String message) {
        this.valid = valid;
        this.message = message;
    }

    public boolean isValid() {
        return valid;
    }

    public void setValid(boolean valid) {
        this.valid = valid;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
