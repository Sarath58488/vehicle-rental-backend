package com.example.vehical.rental.repository;


import com.example.vehical.rental.model.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
        List<Vehicle> findByStatus(String status);
        List<Vehicle> findByTypeAndStatus(String type, String status);
    List<Vehicle> findByTypeAndAvailable(String type, Boolean available);


}

