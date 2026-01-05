package com.divya.NGO.Service;

import com.divya.NGO.Entity.Review;
import com.divya.NGO.Repository.ReviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class ReviewService {
    @Autowired
    private ReviewRepository reviewRepository;
    public Review saveReview(Review review) {
        return reviewRepository.save(review);
    }
    public List<Review> getAllReviews() {
        return reviewRepository.findAll();
    }

    public Double getAverageRating() {
        return reviewRepository.getAverageRating();
    }
}
