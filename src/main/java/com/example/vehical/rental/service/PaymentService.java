package com.example.vehical.rental.service;

import com.example.vehical.rental.model.Booking;
import com.example.vehical.rental.model.Payment;
import com.example.vehical.rental.repository.BookingRepository;
import com.example.vehical.rental.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
    public class PaymentService {

        @Autowired
        private PaymentRepository paymentRepository;

        @Autowired
        private BookingRepository bookingRepository;

        public Payment makePayment(Long bookingId, String method) {

            Booking booking = bookingRepository.findById(bookingId)
                    .orElseThrow(() -> new RuntimeException("Booking not found"));

            Payment payment = new Payment();
            payment.setBooking(booking);
            payment.setAmount(booking.getTotalAmount());
            payment.setPaymentMethod(method);
            payment.setStatus("SUCCESS");
            payment.setPaymentDate(LocalDateTime.now());

            // update booking
            booking.setStatus("PAID");
            bookingRepository.save(booking);

            return paymentRepository.save(payment);
        }
    }

