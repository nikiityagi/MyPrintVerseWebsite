package com.example.mywebsite.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "categories")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String slug;        // "anime", "couples", etc.

    @Column(nullable = false)
    private String name;        // "Famous Anime"

    private String icon;        // "⚡"
    private String description;
    private String gradient;    // "linear-gradient(135deg,#f472b6,#a78bfa)"

    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Image> images;
}
