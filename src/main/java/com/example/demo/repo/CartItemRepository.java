package com.example.demo.repo;

import com.example.demo.domain.CartItem;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CartItemRepository extends MongoRepository<CartItem, String> {

    // Find all cart items for a session
    List<CartItem> findBySessionId(String sessionId);

    // Find a specific cart item by session and product
    @Query("{ 'sessionId': ?0, 'productId': ?1 }")
    Optional<CartItem> findBySessionIdAndProductId(
            String sessionId,
            String productId);

    // Delete all items for a session
    void deleteBySessionId(String sessionId);

    // Count items in cart
    int countBySessionId(String sessionId);
}
