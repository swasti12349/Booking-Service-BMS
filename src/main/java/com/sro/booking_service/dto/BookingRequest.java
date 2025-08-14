    package com.sro.booking_service.dto;

public class BookingRequest {

    private String userId;
    private Long showtimeId;
    private int seats;

    public BookingRequest() {}

    public BookingRequest(String userId, Long showtimeId, int seats) {
        this.userId = userId;
        this.showtimeId = showtimeId;
        this.seats = seats;
    }

    // ✅ Getters/Setters
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public Long getShowtimeId() { return showtimeId; }
    public void setShowtimeId(Long showtimeId) { this.showtimeId = showtimeId; }

    public int getSeats() { return seats; }
    public void setSeats(int seats) { this.seats = seats; }
}
