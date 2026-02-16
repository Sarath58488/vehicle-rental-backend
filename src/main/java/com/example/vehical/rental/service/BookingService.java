package com.example.vehical.rental.service;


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
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private VehicleRepository vehicleRepository;

    @Autowired
    private VehicleLockRepository lockRepository;

    private static final double GST_RATE = 0.18;
    private static final double INSURANCE_RATE = 0.02;
    private static final double LATE_FEE_PER_DAY = 500.0;

    // Create a new booking
    public Booking createBooking(User user, Vehicle vehicle, LocalDate startDate, LocalDate endDate) {
        Optional<VehicleLock> lockOpt = lockRepository.findByVehicleId(vehicle.getId());
        if (lockOpt.isEmpty() || !lockOpt.get().getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Vehicle is not locked for this user");
        }

        long totalDays = ChronoUnit.DAYS.between(startDate, endDate) + 1;
        double baseAmount = vehicle.getPricePerDay() * totalDays;
        double gst = baseAmount * GST_RATE;
        double insurance = baseAmount * INSURANCE_RATE;
        double deposit = baseAmount * 0.2;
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

        // Update vehicle status
        vehicle.setStatus("BOOKED");
        vehicleRepository.save(vehicle);

        // Remove lock
        lockRepository.delete(lockOpt.get());

        return bookingRepository.save(booking);
    }

    // Return vehicle and calculate fees
    public Booking returnVehicle(Booking booking, LocalDate actualReturnDate, double damageFee) {
        long lateDays = ChronoUnit.DAYS.between(booking.getEndDate(), actualReturnDate);
        double lateFee = lateDays > 0 ? lateDays * LATE_FEE_PER_DAY : 0;

        booking.setLateFee(lateFee);
        booking.setDamageFee(damageFee);
        booking.setBaseAmount(booking.getDeposit() - lateFee - damageFee);
        booking.setStatus("COMPLETED");

        // Update vehicle status
        Vehicle vehicle = booking.getVehicle();
        vehicle.setStatus("AVAILABLE");
        vehicleRepository.save(vehicle);

        return bookingRepository.save(booking);
    }

    public Optional<Booking> getBookingById(Long bookingId) {
        return bookingRepository.findById(bookingId);
    }

    public String cancelBooking(Booking booking, String reason) {

        if (booking.getStatus().equals("CANCELLED")) {
            return "Booking already cancelled";
        }

        if (booking.getStatus().equals("COMPLETED")) {
            return "Completed bookings cannot be cancelled";
        }

        LocalDate today = LocalDate.now();

        // Check if cancellation allowed
        if (today.isAfter(booking.getStartDate())) {
            return "Cannot cancel booking after start date";
        }

        // Calculate cancellation fee (10% of total amount)
        double cancellationFee = booking.getTotalAmount() * 0.10;

        booking.setStatus("CANCELLED");
        booking.setDamageFee(0);
        booking.setLateFee(0);
        // Store reason in any field or create a new field if needed

        bookingRepository.save(booking);

        // Update vehicle
        Vehicle vehicle = booking.getVehicle();
        vehicle.setStatus("AVAILABLE");
        vehicleRepository.save(vehicle);

        return "Booking cancelled. Cancellation Fee: " + cancellationFee +
                ", Reason: " + reason;
    }

}

