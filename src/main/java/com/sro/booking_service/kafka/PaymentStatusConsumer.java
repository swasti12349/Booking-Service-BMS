package com.sro.booking_service.kafka;

import com.sro.booking_service.entity.Booking;
import com.sro.booking_service.repository.BookingRepository;
import com.sro.common_dto.dto.PaymentStatusEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class PaymentStatusConsumer {

    @Autowired
    private BookingRepository bookingRepository;

    @KafkaListener(
            topics = "payment-status-events",
            groupId = "booking-service-group-v2",
            containerFactory = "paymentStatusKafkaListenerFactory"
    )
    public void consume(PaymentStatusEvent statusEvent) {
        log.info(">> RECEIVED PaymentStatusEvent bookingId={}, status={}",
                statusEvent.getBookingId(), statusEvent.getStatus());
        bookingRepository.findById(statusEvent.getBookingId())
                .ifPresent(b -> {
                    b.setStatus(statusEvent.getStatus());
                    bookingRepository.save(b);
                    log.info("Updated booking {} -> {}", b.getId(), b.getStatus());
                });
    }
}

