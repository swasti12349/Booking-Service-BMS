package com.sro.booking_service.ServiceImpl;

import com.sro.booking_service.IService.IBookingService;
import com.sro.booking_service.client.PaymentClient;
import com.sro.booking_service.client.PaymentClientFallback;
import com.sro.booking_service.dto.BookingRequest;
import com.sro.booking_service.dto.BookingResponse;
import com.sro.booking_service.dto.PaymentRequest;
import com.sro.booking_service.entity.Booking;
import com.sro.booking_service.entity.BookingEvent;
import com.sro.booking_service.kafka.BookingProducer;
import com.sro.booking_service.repository.BookingRepository;
import com.sro.booking_service.use_case.CreateBookingUseCase;
import com.sro.booking_service.use_case.GetBookingUseCase;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookingServiceImpl implements CreateBookingUseCase, GetBookingUseCase {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private PaymentClient paymentClient;

    @Autowired
    private BookingProducer bookingProducer;


    @Override
    @CircuitBreaker(name="create-booking-cb", fallbackMethod = "createBookingFallback")
    public BookingResponse createBooking(BookingRequest request) {
        Booking booking = new Booking(
                request.getUserId(),
                request.getShowtimeId(),
                request.getSeats(),
                "PENDING"
        );
        booking = bookingRepository.save(booking);

        // 2️⃣ Publish booking event to Kafka
        BookingEvent event = new BookingEvent(
                booking.getId(),
                booking.getUserId(),
                String.valueOf(booking.getShowtimeId()),
                booking.getSeats()
        );

        bookingProducer.sendBookingEvent(event);


        return new BookingResponse(booking.getId(), booking.getStatus());
    }

    private BookingResponse createBookingFallback(BookingRequest request, Throwable ex) {

        // Option A: mark as FAILED (compensation)
        Booking failed = new Booking(
                request.getUserId(),
                request.getShowtimeId(),
                request.getSeats(),
                "FAILED"
        );
        failed = bookingRepository.save(failed);


        return new BookingResponse(failed.getId(), failed.getStatus());
    }

    @Override
    public BookingResponse getBookingById(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found with ID: " + id));
        return new BookingResponse(booking.getId(), booking.getStatus());
    }
}
