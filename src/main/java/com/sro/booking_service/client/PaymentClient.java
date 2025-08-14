package com.sro.booking_service.client;

import com.sro.booking_service.dto.PaymentRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(
        name = "payment-service",
        url = "http://localhost:8092",
        fallback = PaymentClientFallback.class
)
public interface PaymentClient {

    @PostMapping("/payments/process")
    String processPayment(@RequestBody PaymentRequest paymentRequest);
}
