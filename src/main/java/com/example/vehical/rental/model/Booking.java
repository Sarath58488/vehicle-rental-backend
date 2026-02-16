package com.example.vehical.rental.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "booking")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // User who booked
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    // Vehicle being booked
    @ManyToOne
    @JoinColumn(name = "vehicle_id", nullable = false)
    private Vehicle vehicle;

    @Column(nullable = false)
    private LocalDate startDate;

    @Column(nullable = false)
    private LocalDate endDate;

    // PENDING, CONFIRMED, CANCELLED, COMPLETED
    private String status;

    // Billing details
    private int totalDays;

    private double baseAmount;

    private double gst;

    private double insurance;

    private double deposit;

    private double totalAmount;

    private double lateFee;

    private double damageFee;
}
