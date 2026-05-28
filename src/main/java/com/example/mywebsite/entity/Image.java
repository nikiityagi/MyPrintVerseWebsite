package com.example.mywebsite.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "images")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Image {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    private String imageUrl;
    private String color;       // HSL background color
    private String accent;      // accent color for patterns
    private Integer likes;

    // Prices for different products
    private Integer priceBottle;
    private Integer pricePhoneCover;
    private Integer priceTshirt;
    private Integer priceNotebook;
    private Integer priceHanky;
    private Integer priceCup;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    private Category category;
}
