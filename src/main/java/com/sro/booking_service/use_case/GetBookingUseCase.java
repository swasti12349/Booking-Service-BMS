package com.sro.booking_service.use_case;

import com.sro.booking_service.dto.BookingResponse;

public interface GetBookingUseCase {
    BookingResponse getBookingById(Long id);
}