
    package com.example.vehical.rental.model;

import jakarta.persistence.*;
import lombok.*;

    @Entity
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    @Table(name = "vehicle")

    public class Vehicle {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private String brand;

        private String model;

        private String type;
        // CAR, BIKE, SCOOTY, SUV, TRUCK

        private double pricePerDay;

        private boolean available ;

        private String numberPlate;

        @Column(name = "status")
        private String status;

        public void setStatus(String status) {
            this.status = status;
        }

        public String getStatus() {
            return this.status;
        }

    }


