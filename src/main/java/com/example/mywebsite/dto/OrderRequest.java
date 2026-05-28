package com.example.mywebsite.dto;

import lombok.Data;
import java.util.List;

@Data
public class OrderRequest {
    private AddressDto address;
    private String payMode;
    private Double total;
    private List<OrderItemDto> items;

    @Data
    public static class AddressDto {
        private String fullName;
        private String phone;
        private String line1;
        private String line2;
        private String city;
        private String state;
        private String pin;
    }

    @Data
    public static class OrderItemDto {
        private String imageTitle;
        private String productName;
        private String productEmoji;
        private Double price;
    }
}
