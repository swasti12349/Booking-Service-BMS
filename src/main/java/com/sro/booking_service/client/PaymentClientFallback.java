package com.sro.booking_service.client;

import com.sro.booking_service.dto.PaymentRequest;
import org.springframework.stereotype.Component;

@Component
public class PaymentClientFallback implements PaymentClient {
    @Override
    public String processPayment(PaymentRequest paymentRequest) {
        System.out.println(">>> FALLBACK CALLED <<<");
        return "Payment Service is unavailable";
    }
}