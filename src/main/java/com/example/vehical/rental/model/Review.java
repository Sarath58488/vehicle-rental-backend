package com.example.vehical.rental.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "reviews")
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // User who wrote review
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    // Vehicle being reviewed
    @ManyToOne
    @JoinColumn(name = "vehicle_id", nullable = false)
    private Vehicle vehicle;

    private int rating; // 1–5 stars

    private String comment;
}
