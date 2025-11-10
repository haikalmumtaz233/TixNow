package com.example.serverapp.service.dto;

public class ConfirmPaymentRequest {
    private String paymentMethod;

    public ConfirmPaymentRequest() {
    }

    public ConfirmPaymentRequest(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }
}
