package com.sro.booking_service.kafka;

import com.sro.booking_service.entity.BookingEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class BookingProducer {
    @Autowired
    private KafkaTemplate<String, BookingEvent> kafkaTemplate;

    public void sendBookingEvent(BookingEvent event) {
        kafkaTemplate.send("booking-events", event);
    }
}
