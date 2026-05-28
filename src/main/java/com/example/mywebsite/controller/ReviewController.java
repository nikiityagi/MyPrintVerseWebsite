package com.example.mywebsite.controller;

import com.example.mywebsite.dto.ReviewRequest;
import com.example.mywebsite.entity.Review;
import com.example.mywebsite.entity.User;
import com.example.mywebsite.repository.ReviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/reviews")
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewRepository reviewRepository;

    // POST /api/reviews
    @PostMapping
    public ResponseEntity<?> submitReview(@RequestBody ReviewRequest req,
                                          @AuthenticationPrincipal User user) {
        Review review = Review.builder()
                .orderId(req.getOrderId())
                .rating(req.getRating())
                .review(req.getReview())
                .user(user)
                .build();

        reviewRepository.save(review);

        return ResponseEntity.ok(Map.of(
                "message", "Thanks for your review! 💜"
        ));
    }
}
