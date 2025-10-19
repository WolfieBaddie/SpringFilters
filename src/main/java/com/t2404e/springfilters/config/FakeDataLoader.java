package com.t2404e.springfilters.config;

import com.github.javafaker.Faker;
import com.t2404e.springfilters.entity.Category;
import com.t2404e.springfilters.entity.Product;
import com.t2404e.springfilters.repository.CategoryRepository;
import com.t2404e.springfilters.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Random;

@Configuration
public class FakeDataLoader {

    @Bean
    CommandLineRunner seedData(CategoryRepository categoryRepo, ProductRepository productRepo) {
        return args -> {
            if (productRepo.count() > 0 || categoryRepo.count() > 0) {
                System.out.println("⚠️ Dữ liệu đã tồn tại, bỏ qua seeding.");
                return;
            }

            Faker faker = new Faker(new Locale("en"));
            Random random = new Random();

            // Tạo 10 category
            List<Category> categories = new ArrayList<>();
            for (int i = 1; i <= 10; i++) {
                Category c = Category.builder()
                        .name("Category " + i)
                        .description(faker.commerce().department())
                        .build();
                categories.add(categoryRepo.save(c));
            }

            // Tạo 1000 product
            for (int i = 1; i <= 1000; i++) {
                Product p = Product.builder()
                        .name(faker.commerce().productName())
                        .description(faker.lorem().sentence(10))
                        .price(BigDecimal.valueOf(100 + random.nextInt(10000)))
                        .active(random.nextBoolean())
                        .category(categories.get(random.nextInt(categories.size())))
                        .createdAt(LocalDateTime.now().minusDays(random.nextInt(365)))
                        .updatedAt(LocalDateTime.now())
                        .build();

                productRepo.save(p);
            }

            System.out.println(" Seed thành công 10 category và 1000 product vào MySQL!");
        };
    }

}
