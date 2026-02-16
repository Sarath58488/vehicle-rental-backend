package com.example.vehical.rental.service;

import com.example.vehical.rental.model.Review;
import com.example.vehical.rental.repository.ReviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

    @Service
    public class ReviewService {

        @Autowired
        private ReviewRepository reviewRepository;

        public Review addReview(Review review) {
            return reviewRepository.save(review);
        }

        public List<Review> getReviewsForVehicle(Long vehicleId) {
            return reviewRepository.findByVehicleId(vehicleId);
        }
    }


