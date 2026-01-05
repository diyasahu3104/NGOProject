package com.divya.NGO.Controller;

import com.divya.NGO.Entity.Review;
import com.divya.NGO.Service.ReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/review")
public class ReviewController {
    @Autowired
    private ReviewService reviewService;
    public Review addReview(@RequestBody Review review){
        return reviewService.saveReview(review);
    }
    @GetMapping("/showAll")
    public Map<String, Object> getAllReviews() {
        List<Review> reviews = reviewService.getAllReviews();
        Double averageRating = reviewService.getAverageRating();

        Map<String, Object> response = new HashMap<>();
        response.put("averageRating", averageRating != null ? averageRating : 0.0);
        response.put("reviews", reviews);
        return response;
    }
}
