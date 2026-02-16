package com.example.vehical.rental.service;

import com.example.vehical.rental.model.Vehicle;
import com.example.vehical.rental.repository.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VehicleService {

    @Autowired
    private VehicleRepository vehicleRepository;

    // ✅ Add vehicle
    public Vehicle addVehicle(Vehicle vehicle) {
        vehicle.setStatus("AVAILABLE");
        return vehicleRepository.save(vehicle);
    }

    // ✅ Get all vehicles
    public List<Vehicle> getAllVehicles() {
        return vehicleRepository.findAll();
    }

    // ✅ Get available vehicles
    public List<Vehicle> getAvailableVehicles() {
        return vehicleRepository.findByStatus("AVAILABLE");
    }

    // ✅ Update existing vehicle
    public Vehicle updateVehicle(Long id, Vehicle updatedVehicle) {

        Vehicle existing = vehicleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vehicle not found"));

        existing.setBrand(updatedVehicle.getBrand());
        existing.setModel(updatedVehicle.getModel());
        existing.setType(updatedVehicle.getType());
        existing.setPricePerDay(updatedVehicle.getPricePerDay());
        existing.setStatus(updatedVehicle.getStatus());

        return vehicleRepository.save(existing);
    }

    // ✅ Delete vehicle
    public void deleteVehicle(Long id) {
        vehicleRepository.deleteById(id);
    }

    public Optional<Vehicle> getVehicleById(Long id) {
        return vehicleRepository.findById(id);
    }

}
