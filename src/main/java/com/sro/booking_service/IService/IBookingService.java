package com.sro.booking_service.IService;


import com.sro.booking_service.dto.BookingRequest;
import com.sro.booking_service.dto.BookingResponse;

public interface IBookingService {
    BookingResponse createBooking(BookingRequest bookingRequest);
    BookingResponse getBooking(Long id);
}
