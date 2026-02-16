package com.example.vehical.rental.controller;

import com.example.vehical.rental.model.Booking;
import com.example.vehical.rental.model.User;
import com.example.vehical.rental.model.Vehicle;
import com.example.vehical.rental.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Optional;

@RestController
@RequestMapping("/api/bookings")
public class BookController {
    @Autowired
    private BookingService bookingService;

    // CREATE BOOKING API
    @PostMapping("/create")
    public ResponseEntity<Booking> createBooking(@RequestBody Booking b1) {
        System.out.println("**********************create book***************************");

        Booking booking = bookingService.createBooking(
                b1.getUser(),
                b1.getVehicle(),
                b1.getStartDate(),
                b1.getEndDate()
        );

        return ResponseEntity.ok(booking);
    }

    // RETURN VEHICLE API
    @GetMapping("/return/{bookingId}")
    public ResponseEntity<Booking> returnVehicle(@PathVariable Long bookingId,
                                                 @RequestParam String returnDate,
                                                 @RequestParam double damageFee) {

        Booking booking = bookingService.getBookingById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        Booking result = bookingService.returnVehicle(
                booking,
                LocalDate.parse(returnDate),
                damageFee
        );

        return ResponseEntity.ok(result);
    }

    @PostMapping("/cancel/{bookingId}")
    public ResponseEntity<String> cancelBooking(@PathVariable Long bookingId,
                                                @RequestParam String reason) {

        Booking booking = bookingService.getBookingById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        String result = bookingService.cancelBooking(booking, reason);

        return ResponseEntity.ok(result);
    }


    // GET BOOKING API
    @GetMapping("/{id}")
    public ResponseEntity<Optional<Booking>> getBooking(@PathVariable Long id) {
        return ResponseEntity.ok(bookingService.getBookingById(id));
    }


}
