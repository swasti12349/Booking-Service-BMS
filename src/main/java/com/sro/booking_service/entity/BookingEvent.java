package com.sro.booking_service.entity;

import java.io.Serializable;

public class BookingEvent implements Serializable {
    private Long bookingId;
    private String userId;
    private String showtimeId;
    private int seats;

    // All-args constructor
    public BookingEvent(Long bookingId, String userId, String showtimeId, int seats) {
        this.bookingId = bookingId;
        this.userId = userId;
        this.showtimeId = showtimeId;
        this.seats = seats;
    }

    // No-args constructor (needed for deserialization)
    public BookingEvent() {
    }

    // Getters and setters
    public Long getBookingId() {
        return bookingId;
    }

    public void setBookingId(Long bookingId) {
        this.bookingId = bookingId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getShowtimeId() {
        return showtimeId;
    }

    public void setShowtimeId(String showtimeId) {
        this.showtimeId = showtimeId;
    }

    public int getSeats() {
        return seats;
    }

    public void setSeats(int seats) {
        this.seats = seats;
    }

    @Override
    public String toString() {
        return "BookingEvent{" +
                "bookingId='" + bookingId + '\'' +
                ", userId='" + userId + '\'' +
                ", showtimeId='" + showtimeId + '\'' +
                ", seats=" + seats +
                '}';
    }
}
