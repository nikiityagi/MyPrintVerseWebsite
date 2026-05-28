package com.example.mywebsite.repository;

import com.example.mywebsite.entity.Image;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ImageRepository extends JpaRepository<Image, Long> {
    List<Image> findByCategorySlug(String slug);
    List<Image> findByCategoryId(Long categoryId);
}
