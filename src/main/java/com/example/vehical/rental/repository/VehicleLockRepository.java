
package com.example.vehical.rental.repository;

import com.example.vehical.rental.model.VehicleLock;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface VehicleLockRepository extends JpaRepository<VehicleLock, Long> {

    Optional<VehicleLock> findByVehicle_Id(Long vehicleId);

    boolean existsByVehicle_Id(Long vehicleId);


    Optional<VehicleLock> findByVehicleId(Long id);
}
