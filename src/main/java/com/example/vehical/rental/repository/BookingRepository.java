package com.example.vehical.rental.repository;

import com.example.vehical.rental.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByUserId(Long userId);
    List<Booking> findByVehicleIdAndStatus(Long vehicleId, String status);
}
