package com.example.demo.web;

import com.example.demo.domain.CartItem;
import com.example.demo.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import jakarta.servlet.http.HttpSession;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequiredArgsConstructor
@RequestMapping("/cart")
public class CartController {

    private final CartService cartService;

    /**
     * Display cart page
     * Endpoint: GET /cart
     */
    @GetMapping
    public String viewCart(HttpSession session, Model model) {
        String sessionId = session.getId();
        List<CartItem> cartItems = cartService.getCartItems(sessionId);
        BigDecimal total = cartService.getCartTotal(sessionId);
        int itemCount = cartService.getCartItemCount(sessionId);

        model.addAttribute("cartItems", cartItems);
        model.addAttribute("cartTotal", total);
        model.addAttribute("cartItemCount", itemCount);
        model.addAttribute("cartCount", itemCount);

        return "cart/view";
    }

    /**
     * Add product to cart
     * Endpoint: POST /cart/add
     */
    @PostMapping("/add")
    public String addToCart(
            HttpSession session,
            @RequestParam String productId,
            @RequestParam(defaultValue = "1") int quantity,
            RedirectAttributes redirectAttributes) {
        String sessionId = session.getId();

        cartService.addToCart(sessionId, productId, quantity);
        
        int itemCount = cartService.getCartItemCount(sessionId);
        redirectAttributes.addFlashAttribute("message", "Product added to cart successfully!");
        redirectAttributes.addFlashAttribute("cartCount", itemCount);

        return "redirect:/cart";
    }

    /**
     * Add product to cart via AJAX
     * Endpoint: POST /cart/add-ajax
     */
    @PostMapping("/add-ajax")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> addToCartAjax(
            HttpSession session,
            @RequestParam String productId,
            @RequestParam(defaultValue = "1") int quantity) {
        String sessionId = session.getId();

        cartService.addToCart(sessionId, productId, quantity);
        
        int itemCount = cartService.getCartItemCount(sessionId);
        BigDecimal total = cartService.getCartTotal(sessionId);

        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("cartCount", itemCount);
        response.put("cartTotal", total);

        return ResponseEntity.ok(response);
    }

    /**
     * Update cart item quantity
     * Endpoint: POST /cart/update
     */
    @PostMapping("/update")
    public String updateQuantity(
            HttpSession session,
            @RequestParam String cartItemId,
            @RequestParam int quantity,
            RedirectAttributes redirectAttributes) {
        String sessionId = session.getId();

        cartService.updateQuantity(sessionId, cartItemId, quantity);
        redirectAttributes.addFlashAttribute("message", "Cart updated successfully!");
        
        return "redirect:/cart";
    }

    /**
     * Remove item from cart
     * Endpoint: POST /cart/remove
     */
    @PostMapping("/remove")
    public String removeFromCart(
            HttpSession session,
            @RequestParam String cartItemId,
            RedirectAttributes redirectAttributes) {
        String sessionId = session.getId();

        cartService.removeFromCart(sessionId, cartItemId);
        redirectAttributes.addFlashAttribute("message", "Item removed from cart!");
        
        return "redirect:/cart";
    }

    /**
     * Get cart count (for header display)
     * Endpoint: GET /cart/count
     */
    @GetMapping("/count")
    @ResponseBody
    public ResponseEntity<Map<String, Integer>> getCartCount(HttpSession session) {
        String sessionId = session.getId();
        int count = cartService.getCartItemCount(sessionId);
        
        Map<String, Integer> response = new HashMap<>();
        response.put("count", count);
        
        return ResponseEntity.ok(response);
    }

    /**
     * Clear entire cart
     * Endpoint: POST /cart/clear
     */
    @PostMapping("/clear")
    public String clearCart(HttpSession session, RedirectAttributes redirectAttributes) {
        String sessionId = session.getId();
        cartService.clearCart(sessionId);
        redirectAttributes.addFlashAttribute("message", "Cart cleared!");
        
        return "redirect:/cart";
    }
}
