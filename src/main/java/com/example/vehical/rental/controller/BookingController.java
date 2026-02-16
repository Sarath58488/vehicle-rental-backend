package com.example.vehical.rental.controller;

import com.example.vehical.rental.model.Booking;
import com.example.vehical.rental.model.Vehicle;
import com.example.vehical.rental.model.VehicleLock;
import com.example.vehical.rental.model.User;
import com.example.vehical.rental.repository.BookingRepository;
import com.example.vehical.rental.repository.VehicleLockRepository;
import com.example.vehical.rental.repository.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.temporal.ChronoUnit;
import java.time.LocalDate;
import java.util.Optional;

@Service
public class BookingController {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private VehicleRepository vehicleRepository;

    @Autowired
    private VehicleLockRepository lockRepository;

    private static final double GST_RATE = 0.18;
    private static final double INSURANCE_RATE = 0.02;
    private static final double LATE_FEE_PER_DAY = 500.0;

    // ✅ CREATE BOOKING
    public Booking createBooking(User user, Vehicle vehicle,
                                 LocalDate startDate, LocalDate endDate) {

        Optional<VehicleLock> lockOpt = lockRepository.findByVehicle_Id(vehicle.getId());

        if (lockOpt.isEmpty() || !lockOpt.get().getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Vehicle is not locked by this user");
        }

        long totalDays = ChronoUnit.DAYS.between(startDate, endDate) + 1;

        double baseAmount = vehicle.getPricePerDay() * totalDays;
        double gst = baseAmount * GST_RATE;
        double insurance = baseAmount * INSURANCE_RATE;
        double deposit = baseAmount * 0.20;
        double totalAmount = baseAmount + gst + insurance + deposit;

        Booking booking = new Booking();
        booking.setUser(user);
        booking.setVehicle(vehicle);
        booking.setStartDate(startDate);
        booking.setEndDate(endDate);
        booking.setTotalDays((int) totalDays);
        booking.setBaseAmount(baseAmount);
        booking.setGst(gst);
        booking.setInsurance(insurance);
        booking.setDeposit(deposit);
        booking.setTotalAmount(totalAmount);
        booking.setStatus("CONFIRMED");

        // ✅ UPDATE VEHICLE
        vehicle.setStatus("BOOKED");
        vehicleRepository.save(vehicle);

        // ✅ REMOVE LOCK
        lockRepository.delete(lockOpt.get());

        return bookingRepository.save(booking);
    }

    // ✅ RETURN VEHICLE
    public Booking returnVehicle(Booking booking, LocalDate actualReturnDate, double damageFee) {

        long lateDays = ChronoUnit.DAYS.between(booking.getEndDate(), actualReturnDate);
        double lateFee = lateDays > 0 ? lateDays * LATE_FEE_PER_DAY : 0;

        booking.setLateFee(lateFee);
        booking.setDamageFee(damageFee);
        booking.setStatus("COMPLETED");

        // ✅ UPDATE VEHICLE STATUS
        Vehicle vehicle = booking.getVehicle();
        vehicle.setStatus("AVAILABLE");
        vehicleRepository.save(vehicle);

        return bookingRepository.save(booking);
    }

    // ✅ FIXED: NOW RETURNS DATA PROPERLY
    public Optional<Booking> getBookingById(Long bookingId) {
        return bookingRepository.findById(bookingId);
    }
}
