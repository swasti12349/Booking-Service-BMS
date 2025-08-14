package com.sro.booking_service.dto;

public class PaymentRequest {

    private Long bookingId;
    private String userId;
    private double amount;

    public PaymentRequest() {}

    public PaymentRequest(Long bookingId, String userId, double amount) {
        this.bookingId = bookingId;
        this.userId = userId;
        this.amount = amount;
    }

    // ✅ Getters/Setters
    public Long getBookingId() { return bookingId; }
    public void setBookingId(Long bookingId) { this.bookingId = bookingId; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
}
