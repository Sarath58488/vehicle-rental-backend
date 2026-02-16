package com.example.vehical.rental.service;

import com.example.vehical.rental.model.Vehicle;
import com.example.vehical.rental.model.VehicleLock;
import com.example.vehical.rental.model.User;
import com.example.vehical.rental.repository.VehicleLockRepository;
import com.example.vehical.rental.repository.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class VehicleLockService {

    @Autowired
    private VehicleLockRepository lockRepository;

    @Autowired
    private VehicleRepository vehicleRepository;

    // Lock a vehicle for 5 minutes
   public VehicleLock lockVehicle(Vehicle vehicle, User user) {

        if (!vehicle.getStatus().equals("AVAILABLE")) {
            throw new RuntimeException("Vehicle is not available");
        }

        if (lockRepository.existsByVehicle_Id(vehicle.getId())) {
            throw new RuntimeException("Vehicle already locked");
        }

        LocalDateTime now = LocalDateTime.now();
        LocalDateTime lockEnd = now.plusMinutes(5);

        VehicleLock lock = new VehicleLock(vehicle, user, now, lockEnd);
        vehicle.setStatus("TEMP_LOCKED");

        vehicleRepository.save(vehicle);
        return lockRepository.save(lock);
    }


    // Auto-release expired locks every 1 minute
    @Scheduled(fixedRate = 60000)
    public void releaseExpiredLocks() {

        LocalDateTime now = LocalDateTime.now();

        lockRepository.findAll().forEach(lock -> {

            if (lock.getLockEnd().isBefore(now)) {

                Vehicle vehicle = lock.getVehicle();
                vehicle.setStatus("AVAILABLE");

                vehicleRepository.save(vehicle);
                lockRepository.delete(lock);
            }
        });
    }

    // Check if vehicle is locked
    public boolean isVehicleLocked(Long vehicleId) {
        return lockRepository.existsByVehicle_Id(vehicleId);
    }
}
