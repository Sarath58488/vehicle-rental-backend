package com.example.vehical.rental.controller;

import com.example.vehical.rental.model.User;
import com.example.vehical.rental.model.Vehicle;
import com.example.vehical.rental.model.VehicleLock;
import com.example.vehical.rental.service.UserService;
import com.example.vehical.rental.service.VehicleLockService;
import com.example.vehical.rental.service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {

    @Autowired
    private VehicleService vehicleService;

    @Autowired
    private VehicleLockService lockService;

    @Autowired
    private UserService userService;

    // Add vehicle (admin)
    @PostMapping("/add")
    public ResponseEntity<Vehicle> addVehicle(@RequestBody Vehicle vehicle) {
        Vehicle added = vehicleService.addVehicle(vehicle);
        return ResponseEntity.ok(added);
    }
    // ✅ GET ALL VEHICLES
    @GetMapping("/all")
    public ResponseEntity<List<Vehicle>> getAllVehicles() {
        return ResponseEntity.ok(vehicleService.getAllVehicles());
    }

    // List all available vehicles
    @GetMapping("/available")
    public ResponseEntity<List<Vehicle>> getAvailableVehicles() {
        List<Vehicle> vehicles = vehicleService.getAvailableVehicles();
        return ResponseEntity.ok(vehicles);
    }
    // ✅ UPDATE VEHICLE
    @PutMapping("/update/{id}")
    public ResponseEntity<Vehicle> updateVehicle(@PathVariable Long id,
                                                 @RequestBody Vehicle vehicle) {
        return ResponseEntity.ok(vehicleService.updateVehicle(id, vehicle));
    }
    // ✅ DELETE VEHICLE
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteVehicle(@PathVariable Long id) {
        vehicleService.deleteVehicle(id);
        return ResponseEntity.ok("Vehicle deleted successfully ✅");
    }

    // Lock vehicle temporarily for booking
    @PostMapping("/lock/{vehicleId}/user/{userId}")
    public ResponseEntity<?> lockVehicle(
            @PathVariable Long vehicleId,
            @PathVariable Long userId) {
        System.out.println("******************* lockVehicle ***********************");
        Optional<Vehicle> vehicleOpt = vehicleService.getVehicleById(vehicleId);
        Optional<User> userOpt = userService.findById(userId);

        if (vehicleOpt.isEmpty()) {
            return ResponseEntity.badRequest().body("Vehicle not found");
        }

        if (userOpt.isEmpty()) {
            return ResponseEntity.badRequest().body("User not found");
        }

        VehicleLock lock = lockService.lockVehicle(vehicleOpt.get(), userOpt.get());
        return ResponseEntity.ok(lock);
    }


}


