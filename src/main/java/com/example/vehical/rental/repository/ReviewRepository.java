package com.example.vehical.rental.repository;


import com.example.vehical.rental.model.Review;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Long> {
    List<Review> findByVehicleId(Long vehicleId); // reviews for a vehicle
    List<Review> findByUserId(Long userId);
}

