package com.example.mywebsite.controller;

import com.example.mywebsite.entity.Category;
import com.example.mywebsite.entity.Image;
import com.example.mywebsite.repository.CategoryRepository;
import com.example.mywebsite.repository.ImageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryRepository categoryRepository;
    private final ImageRepository imageRepository;

    // GET /api/categories
    @GetMapping
    public ResponseEntity<List<Map<String, Object>>> getAllCategories() {
        List<Category> categories = categoryRepository.findAll();
        List<Map<String, Object>> result = new ArrayList<>();

        for (Category c : categories) {
            Map<String, Object> map = new LinkedHashMap<>();
            map.put("id", c.getSlug());
            map.put("name", c.getName());
            map.put("icon", c.getIcon());
            map.put("desc", c.getDescription());
            map.put("gradient", c.getGradient());
            map.put("imageCount", c.getImages() != null ? c.getImages().size() : 0);
            result.add(map);
        }

        return ResponseEntity.ok(result);
    }

    // GET /api/categories/{slug}/images
    @GetMapping("/{slug}/images")
    public ResponseEntity<List<Map<String, Object>>> getImagesByCategory(@PathVariable String slug) {
        List<Image> images = imageRepository.findByCategorySlug(slug);
        List<Map<String, Object>> result = new ArrayList<>();

        for (Image img : images) {
            Map<String, Object> map = new LinkedHashMap<>();
            map.put("id", img.getId().toString());
            map.put("catId", slug);
            map.put("title", img.getTitle());
            map.put("imageUrl", img.getImageUrl());
            map.put("color", img.getColor());
            map.put("accent", img.getAccent());
            map.put("likes", img.getLikes());
            map.put("price", Map.of(
                    "bottle", img.getPriceBottle(),
                    "phone_cover", img.getPricePhoneCover(),
                    "tshirt", img.getPriceTshirt(),
                    "notebook", img.getPriceNotebook(),
                    "hanky", img.getPriceHanky(),
                    "cup", img.getPriceCup()
            ));
            result.add(map);
        }

        return ResponseEntity.ok(result);
    }
}
