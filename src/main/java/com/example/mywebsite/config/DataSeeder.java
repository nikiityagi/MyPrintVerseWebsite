package com.example.mywebsite.config;

import com.example.mywebsite.entity.Category;
import com.example.mywebsite.entity.Image;
import com.example.mywebsite.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final CategoryRepository categoryRepository;

    @Override
    public void run(String... args) {
        // Seed only if DB is empty
        if (categoryRepository.count() > 0) return;

        System.out.println("🌱 Seeding PrintVerse data...");

        Object[][] cats = {
                {"couples",  "Couples",      "💕", "Romantic designs for two",   "linear-gradient(135deg,#f472b6,#ec4899)"},
                {"cartoons", "Cartoons",     "🎨", "Fun animated characters",   "linear-gradient(135deg,#a78bfa,#7c3aed)"},
                {"anime",    "Famous Anime", "⚡", "Iconic anime artwork",      "linear-gradient(135deg,#f472b6,#a78bfa)"},
                {"nature",   "Nature",       "🌿", "Beautiful landscapes",      "linear-gradient(135deg,#34d399,#a78bfa)"},
                {"minimal",  "Minimal Art",  "◯",  "Clean aesthetic designs",   "linear-gradient(135deg,#f9a8d4,#c4b5fd)"},
                {"retro",    "Retro Vibes",  "🌅", "Nostalgic throwbacks",      "linear-gradient(135deg,#fbbf24,#f472b6)"},
                {"gaming",   "Gaming",       "🎮", "Epic gamer aesthetics",     "linear-gradient(135deg,#7c3aed,#3b82f6)"},
                {"pets",     "Cute Pets",    "🐾", "Adorable animal art",       "linear-gradient(135deg,#f9a8d4,#f472b6)"},
        };

        for (Object[] c : cats) {
            String slug = (String) c[0];
            Category category = Category.builder()
                    .slug(slug)
                    .name((String) c[1])
                    .icon((String) c[2])
                    .description((String) c[3])
                    .gradient((String) c[4])
                    .build();

            // Generate 12 sample images per category
            List<Image> images = new ArrayList<>();
            for (int i = 1; i <= 12; i++) {
                int hue = (i * 37 + slug.length() * 50) % 360;
                int hue2 = (hue + 30) % 360;
                images.add(Image.builder()
                        .title(capitalize(slug) + " Design " + i)
                        .color("hsl(" + hue + ", 60%, " + (30 + (i % 4) * 8) + "%)")
                        .accent("hsl(" + hue2 + ", 70%, 65%)")
                        .likes((int) (Math.random() * 2000) + 100)
                        .priceBottle(349)
                        .pricePhoneCover(299)
                        .priceTshirt(499)
                        .priceNotebook(399)
                        .priceHanky(199)
                        .priceCup(279)
                        .category(category)
                        .build());
            }
            category.setImages(images);
            categoryRepository.save(category);
        }

        System.out.println("✅ Seeded 8 categories with 96 images!");
    }

    private String capitalize(String s) {
        return s.substring(0, 1).toUpperCase() + s.substring(1);
    }
}
