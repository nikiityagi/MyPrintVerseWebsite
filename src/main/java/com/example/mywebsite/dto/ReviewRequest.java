package com.example.mywebsite.dto;

import lombok.Data;

@Data
public class ReviewRequest {
    private String orderId;
    private Integer rating;
    private String review;
}
