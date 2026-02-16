package com.example.vehical.rental.controller;

import com.example.vehical.rental.model.Payment;
import com.example.vehical.rental.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

    @RestController
    @RequestMapping("/api/payments")
    @CrossOrigin(origins = "*")

    public class PaymentController {
        @Autowired
        private PaymentService paymentService;

        @PostMapping("/pay/{bookingId}")
        public ResponseEntity<Payment> makePayment(
                @PathVariable Long bookingId,
                @RequestParam String method) {

            Payment payment = paymentService.makePayment(bookingId, method);
            return ResponseEntity.ok(payment);
        }
    }


