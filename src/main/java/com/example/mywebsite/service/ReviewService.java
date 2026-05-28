package com.example.mywebsite.service;

import com.example.mywebsite.dto.ReviewRequest;
import com.example.mywebsite.entity.Review;
import com.example.mywebsite.entity.User;
import com.example.mywebsite.repository.ReviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewRepository reviewRepository;

    public Map<String, String> submitReview(ReviewRequest req, User user) {
        Review review = Review.builder()
                .orderId(req.getOrderId())
                .rating(req.getRating())
                .review(req.getReview())
                .user(user)
                .build();

        reviewRepository.save(review);

        return Map.of("message", "Thanks for your review! 💜");
    }
}
