package com.example.vehical.rental.repository;

import com.example.vehical.rental.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
    List<Payment> findByBooking_User_Id(Long userId);
    // all payments by a user
        List<Payment> findByBookingId(Long bookingId); // payment linked to a booking
    }


