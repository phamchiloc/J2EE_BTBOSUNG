package com.example.demo.repo;

import com.example.demo.domain.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends MongoRepository<Product, String> {

    // Search products by name (case-insensitive)
    Page<Product> findByNameContainingIgnoreCase(String keyword, Pageable pageable);

    // Filter by category
    Page<Product> findByCategoryId(String categoryId, Pageable pageable);

    // Search by keyword and filter by category
    Page<Product> findByNameContainingIgnoreCaseAndCategoryId(String keyword, String categoryId, Pageable pageable);
}
