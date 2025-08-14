package com.sro.booking_service.use_case;

import com.sro.booking_service.dto.BookingRequest;
import com.sro.booking_service.dto.BookingResponse;

public interface CreateBookingUseCase {
    BookingResponse createBooking(BookingRequest request);
}