package com.example.demo.config;

import com.example.demo.domain.Category;
import com.example.demo.domain.Product;
import com.example.demo.repo.CategoryRepository;
import com.example.demo.repo.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Data initialization configuration
 * Loads sample data on application startup
 */
@Configuration
@RequiredArgsConstructor
@Slf4j
public class DataInitializer {

    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    @Bean
    CommandLineRunner initDatabase() {
        return args -> {
            log.info("Initializing database with sample data...");

            // Check if data already exists
            if (categoryRepository.count() > 0) {
                log.info("Database already initialized. Skipping...");
                return;
            }

            // Create Categories
            Category electronics = Category.builder()
                .name("Electronics")
                .description("Electronic devices and gadgets")
                .createdAt(LocalDateTime.now())
                .build();

            Category clothing = Category.builder()
                .name("Clothing")
                .description("Fashion and apparel")
                .createdAt(LocalDateTime.now())
                .build();

            Category books = Category.builder()
                .name("Books")
                .description("Books and publications")
                .createdAt(LocalDateTime.now())
                .build();

            Category home = Category.builder()
                .name("Home & Garden")
                .description("Home improvement and garden supplies")
                .createdAt(LocalDateTime.now())
                .build();

            Category sports = Category.builder()
                .name("Sports & Outdoors")
                .description("Sports equipment and outdoor gear")
                .createdAt(LocalDateTime.now())
                .build();

            List<Category> categories = Arrays.asList(electronics, clothing, books, home, sports);
            categoryRepository.saveAll(categories);

            // Create a map for easy category ID lookup
            Map<String, String> categoryMap = new HashMap<>();
            categories.forEach(c -> categoryMap.put(c.getName(), c.getId()));
            log.info("Created {} categories", categories.size());

            // Create Products
            List<Product> products = Arrays.asList(
                // Electronics
                Product.builder()
                    .name("Smartphone X Pro")
                    .description("Latest flagship smartphone with advanced camera system and 5G connectivity.")
                    .price(new BigDecimal("999.99"))
                    .imageUrl("https://images.unsplash.com/photo-1511707171634-5f897ff02aa9?w=400")
                    .categoryId(categoryMap.get("Electronics"))
                    .createdAt(LocalDateTime.now())
                    .build(),

                Product.builder()
                    .name("Wireless Headphones")
                    .description("Premium noise-cancelling wireless headphones with 30-hour battery life.")
                    .price(new BigDecimal("299.99"))
                    .imageUrl("https://images.unsplash.com/photo-1505740420928-5e560c06d30e?w=400")
                    .categoryId(categoryMap.get("Electronics"))
                    .createdAt(LocalDateTime.now())
                    .build(),

                Product.builder()
                    .name("Smart Watch Series 5")
                    .description("Advanced smartwatch with health monitoring and GPS tracking.")
                    .price(new BigDecimal("399.99"))
                    .imageUrl("https://images.unsplash.com/photo-1523275335684-37898b6baf30?w=400")
                    .categoryId(categoryMap.get("Electronics"))
                    .createdAt(LocalDateTime.now())
                    .build(),

                Product.builder()
                    .name("Laptop Pro 15")
                    .description("Professional laptop with high-performance processor and stunning display.")
                    .price(new BigDecimal("1499.99"))
                    .imageUrl("https://images.unsplash.com/photo-1496181133206-80ce9b88a853?w=400")
                    .categoryId(categoryMap.get("Electronics"))
                    .createdAt(LocalDateTime.now())
                    .build(),

                Product.builder()
                    .name("Bluetooth Speaker")
                    .description("Portable Bluetooth speaker with 360-degree sound and waterproof design.")
                    .price(new BigDecimal("79.99"))
                    .imageUrl("https://images.unsplash.com/photo-1608043152269-423dbba4e7e1?w=400")
                    .categoryId(categoryMap.get("Electronics"))
                    .createdAt(LocalDateTime.now())
                    .build(),

                // Clothing
                Product.builder()
                    .name("Classic Denim Jacket")
                    .description("Timeless denim jacket perfect for any casual outfit.")
                    .price(new BigDecimal("89.99"))
                    .imageUrl("https://images.unsplash.com/photo-1523275335684-37898b6baf30?w=400")
                    .categoryId(categoryMap.get("Clothing"))
                    .createdAt(LocalDateTime.now())
                    .build(),

                Product.builder()
                    .name("Cotton T-Shirt Pack")
                    .description("Pack of 3 premium cotton t-shirts in assorted colors.")
                    .price(new BigDecimal("49.99"))
                    .imageUrl("https://images.unsplash.com/photo-1521572163474-6864f9cf17ab?w=400")
                    .categoryId(categoryMap.get("Clothing"))
                    .createdAt(LocalDateTime.now())
                    .build(),

                Product.builder()
                    .name("Running Shoes")
                    .description("Lightweight running shoes with advanced cushioning technology.")
                    .price(new BigDecimal("129.99"))
                    .imageUrl("https://images.unsplash.com/photo-1542291026-7eec264c27ff?w=400")
                    .categoryId(categoryMap.get("Clothing"))
                    .createdAt(LocalDateTime.now())
                    .build(),

                Product.builder()
                    .name("Leather Wallet")
                    .description("Genuine leather wallet with RFID blocking technology.")
                    .price(new BigDecimal("59.99"))
                    .imageUrl("https://images.unsplash.com/photo-1627123424574-181ce5171c98?w=400")
                    .categoryId(categoryMap.get("Clothing"))
                    .createdAt(LocalDateTime.now())
                    .build(),

                Product.builder()
                    .name("Summer Dress")
                    .description("Elegant summer dress with floral pattern and comfortable fit.")
                    .price(new BigDecimal("79.99"))
                    .imageUrl("https://images.unsplash.com/photo-1572804013309-59a88b7e92f1?w=400")
                    .categoryId(categoryMap.get("Clothing"))
                    .createdAt(LocalDateTime.now())
                    .build(),

                // Books
                Product.builder()
                    .name("The Art of Programming")
                    .description("Comprehensive guide to software development best practices.")
                    .price(new BigDecimal("44.99"))
                    .imageUrl("https://images.unsplash.com/photo-1532012197267-da84d127e765?w=400")
                    .categoryId(categoryMap.get("Books"))
                    .createdAt(LocalDateTime.now())
                    .build(),

                Product.builder()
                    .name("Mystery Novel Collection")
                    .description("Box set of 5 bestselling mystery novels.")
                    .price(new BigDecimal("34.99"))
                    .imageUrl("https://images.unsplash.com/photo-1512820790803-83ca734da794?w=400")
                    .categoryId(categoryMap.get("Books"))
                    .createdAt(LocalDateTime.now())
                    .build(),

                Product.builder()
                    .name("Cookbook: World Cuisines")
                    .description("Explore flavors from around the world with 200+ recipes.")
                    .price(new BigDecimal("29.99"))
                    .imageUrl("https://images.unsplash.com/photo-1544947950-fa07a98d237f?w=400")
                    .categoryId(categoryMap.get("Books"))
                    .createdAt(LocalDateTime.now())
                    .build(),

                Product.builder()
                    .name("Self-Help: Mindfulness")
                    .description("Guide to practicing mindfulness and reducing stress.")
                    .price(new BigDecimal("19.99"))
                    .imageUrl("https://images.unsplash.com/photo-1589829545856-d10d557cf95f?w=400")
                    .categoryId(categoryMap.get("Books"))
                    .createdAt(LocalDateTime.now())
                    .build(),

                Product.builder()
                    .name("Science Fiction Anthology")
                    .description("Collection of classic and modern science fiction short stories.")
                    .price(new BigDecimal("24.99"))
                    .imageUrl("https://images.unsplash.com/photo-1614544048935-58c1e15278ca?w=400")
                    .categoryId(categoryMap.get("Books"))
                    .createdAt(LocalDateTime.now())
                    .build(),

                // Home & Garden
                Product.builder()
                    .name("Smart LED Light Bulbs")
                    .description("Pack of 4 WiFi-enabled color-changing LED bulbs.")
                    .price(new BigDecimal("39.99"))
                    .imageUrl("https://images.unsplash.com/photo-1550989460-0adf9ea622e2?w=400")
                    .categoryId(categoryMap.get("Home & Garden"))
                    .createdAt(LocalDateTime.now())
                    .build(),

                Product.builder()
                    .name("Garden Tool Set")
                    .description("Complete 10-piece garden tool set with carrying case.")
                    .price(new BigDecimal("69.99"))
                    .imageUrl("https://images.unsplash.com/photo-1416879595882-3373a0480b5b?w=400")
                    .categoryId(categoryMap.get("Home & Garden"))
                    .createdAt(LocalDateTime.now())
                    .build(),

                Product.builder()
                    .name("Decorative Throw Pillows")
                    .description("Set of 2 decorative throw pillows with removable covers.")
                    .price(new BigDecimal("34.99"))
                    .imageUrl("https://images.unsplash.com/photo-1584100936595-c0654b55a2e6?w=400")
                    .categoryId(categoryMap.get("Home & Garden"))
                    .createdAt(LocalDateTime.now())
                    .build(),

                Product.builder()
                    .name("Kitchen Knife Set")
                    .description("Professional 8-piece stainless steel knife set with block.")
                    .price(new BigDecimal("149.99"))
                    .imageUrl("https://images.unsplash.com/photo-1593642632823-8f78536788c6?w=400")
                    .categoryId(categoryMap.get("Home & Garden"))
                    .createdAt(LocalDateTime.now())
                    .build(),

                Product.builder()
                    .name("Scented Candle Set")
                    .description("Set of 6 aromatherapy scented candles in glass jars.")
                    .price(new BigDecimal("29.99"))
                    .imageUrl("https://images.unsplash.com/photo-1602166556182-15c1752a12a9?w=400")
                    .categoryId(categoryMap.get("Home & Garden"))
                    .createdAt(LocalDateTime.now())
                    .build(),

                // Sports & Outdoors
                Product.builder()
                    .name("Yoga Mat Premium")
                    .description("Extra thick yoga mat with non-slip surface and carrying strap.")
                    .price(new BigDecimal("39.99"))
                    .imageUrl("https://images.unsplash.com/photo-1601925260368-ae2f83cf8b7f?w=400")
                    .categoryId(categoryMap.get("Sports & Outdoors"))
                    .createdAt(LocalDateTime.now())
                    .build(),

                Product.builder()
                    .name("Camping Tent 4-Person")
                    .description("Waterproof camping tent with easy setup for 4 people.")
                    .price(new BigDecimal("199.99"))
                    .imageUrl("https://images.unsplash.com/photo-1478131143081-80f7f84ca84d?w=400")
                    .categoryId(categoryMap.get("Sports & Outdoors"))
                    .createdAt(LocalDateTime.now())
                    .build(),

                Product.builder()
                    .name("Mountain Bike")
                    .description("21-speed mountain bike with aluminum frame and front suspension.")
                    .price(new BigDecimal("549.99"))
                    .imageUrl("https://images.unsplash.com/photo-1532298229144-0ec0c57515c7?w=400")
                    .categoryId(categoryMap.get("Sports & Outdoors"))
                    .createdAt(LocalDateTime.now())
                    .build(),

                Product.builder()
                    .name("Fitness Tracker Band")
                    .description("Water-resistant fitness tracker with heart rate monitor.")
                    .price(new BigDecimal("79.99"))
                    .imageUrl("https://images.unsplash.com/photo-1575311373947-3371a1c06a97?w=400")
                    .categoryId(categoryMap.get("Sports & Outdoors"))
                    .createdAt(LocalDateTime.now())
                    .build(),

                Product.builder()
                    .name("Basketball Official Size")
                    .description("Official size and weight indoor/outdoor basketball.")
                    .price(new BigDecimal("29.99"))
                    .imageUrl("https://images.unsplash.com/photo-1519861531473-9200262188bf?w=400")
                    .categoryId(categoryMap.get("Sports & Outdoors"))
                    .createdAt(LocalDateTime.now())
                    .build()
            );

            productRepository.saveAll(products);
            log.info("Created {} products", products.size());
            log.info("Database initialization completed successfully!");
        };
    }
}
