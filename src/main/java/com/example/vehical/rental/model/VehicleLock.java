package com.example.vehical.rental.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

    @Entity
    @Table(name = "vehicle_locks")
    public class VehicleLock {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        // The vehicle that is temporarily locked
        @ManyToOne
        @JoinColumn(name = "vehicle_id", nullable = false)
        private Vehicle vehicle;

        // The user who locked the vehicle
        @ManyToOne
        @JoinColumn(name = "user_id", nullable = false)
        private User user;

        // Lock start time
        @Column(name = "lock_start", nullable = false)
        private LocalDateTime lockStart;

        // Lock expiry time (e.g., 5 minutes after lockStart)
        @Column(name = "lock_end", nullable = false)
        private LocalDateTime lockEnd;

        // Constructors
        public VehicleLock() {
        }

        public VehicleLock(Vehicle vehicle, User user, LocalDateTime lockStart, LocalDateTime lockEnd) {
            this.vehicle = vehicle;
            this.user = user;
            this.lockStart = lockStart;
            this.lockEnd = lockEnd;
        }

        // Getters and Setters
        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }

        public Vehicle getVehicle() { return vehicle; }
        public void setVehicle(Vehicle vehicle) { this.vehicle = vehicle; }

        public User getUser() { return user; }
        public void setUser(User user) { this.user = user; }

        public LocalDateTime getLockStart() { return lockStart; }
        public void setLockStart(LocalDateTime lockStart) { this.lockStart = lockStart; }

        public LocalDateTime getLockEnd() { return lockEnd; }
        public void setLockEnd(LocalDateTime lockEnd) { this.lockEnd = lockEnd; }
    }

