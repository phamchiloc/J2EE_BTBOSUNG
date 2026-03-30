package com.example.demo.service;

import com.example.demo.domain.CartItem;
import com.example.demo.domain.Product;
import com.example.demo.repo.CartItemRepository;
import com.example.demo.repo.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Transactional
public class CartService {

    private final CartItemRepository cartItemRepository;
    private final ProductRepository productRepository;

    /**
     * Add product to cart
     * If product already exists, increment quantity
     */
    public CartItem addToCart(String sessionId, String productId, int quantity) {
        Product product = productRepository.findById(productId)
            .orElseThrow(() -> new RuntimeException("Product not found: " + productId));

        Optional<CartItem> existingItem = cartItemRepository.findBySessionIdAndProductId(sessionId, productId);

        if (existingItem.isPresent()) {
            CartItem item = existingItem.get();
            item.setQuantity(item.getQuantity() + quantity);
            return cartItemRepository.save(item);
        } else {
            CartItem newItem = CartItem.builder()
                .sessionId(sessionId)
                .productId(productId)
                .quantity(quantity)
                .build();
            return cartItemRepository.save(newItem);
        }
    }

    /**
     * Get all cart items for a session
     */
    public List<CartItem> getCartItems(String sessionId) {
        List<CartItem> items = cartItemRepository.findBySessionId(sessionId);
        items.forEach(item -> productRepository.findById(item.getProductId()).ifPresent(product -> {
            item.setProductName(product.getName());
            item.setProductPrice(product.getPrice());
        }));
        return items;
    }

    /**
     * Update quantity of a cart item
     */
    public CartItem updateQuantity(String sessionId, String cartItemId, int quantity) {
        CartItem item = cartItemRepository.findById(cartItemId)
            .orElseThrow(() -> new RuntimeException("Cart item not found: " + cartItemId));

        // Verify item belongs to session
        if (!item.getSessionId().equals(sessionId)) {
            throw new RuntimeException("Cart item does not belong to this session");
        }

        if (quantity <= 0) {
            cartItemRepository.delete(item);
            return null;
        }

        item.setQuantity(quantity);
        return cartItemRepository.save(item);
    }

    /**
     * Remove item from cart
     */
    public void removeFromCart(String sessionId, String cartItemId) {
        CartItem item = cartItemRepository.findById(cartItemId)
            .orElseThrow(() -> new RuntimeException("Cart item not found: " + cartItemId));

        if (!item.getSessionId().equals(sessionId)) {
            throw new RuntimeException("Cart item does not belong to this session");
        }

        cartItemRepository.delete(item);
    }

    /**
     * Clear entire cart
     */
    public void clearCart(String sessionId) {
        cartItemRepository.deleteBySessionId(sessionId);
    }

    /**
     * Calculate total amount for cart
     */
    public BigDecimal getCartTotal(String sessionId) {
        List<CartItem> items = cartItemRepository.findBySessionId(sessionId);
        return items.stream()
            .map(item -> {
                Product product = productRepository.findById(item.getProductId()).orElse(null);
                return product != null ? product.getPrice().multiply(BigDecimal.valueOf(item.getQuantity())) : BigDecimal.ZERO;
            })
            .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    /**
     * Get cart item count
     */
    public int getCartItemCount(String sessionId) {
        return cartItemRepository.countBySessionId(sessionId);
    }

    /**
     * Get cart item by ID
     */
    public CartItem getCartItemById(String id) {
        return cartItemRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Cart item not found: " + id));
    }
}
