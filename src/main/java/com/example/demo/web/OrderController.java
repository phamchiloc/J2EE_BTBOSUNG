package com.example.demo.web;

import com.example.demo.domain.Order;
import com.example.demo.service.CartService;
import com.example.demo.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import jakarta.servlet.http.HttpSession;

import java.util.Map;

@Controller
@RequiredArgsConstructor
@RequestMapping("/checkout")
public class OrderController {

    private final OrderService orderService;
    private final CartService cartService;

    /**
     * Display checkout form
     * Endpoint: GET /checkout
     */
    @GetMapping
    public String showCheckoutForm(Model model, HttpSession session) {
        String sessionId = session.getId();
        // Check if cart is empty
        int cartCount = cartService.getCartItemCount(sessionId);
        if (cartCount == 0) {
            return "redirect:/products?error=empty_cart";
        }

        CheckoutForm checkoutForm = new CheckoutForm();
        model.addAttribute("checkoutForm", checkoutForm);
        model.addAttribute("cartTotal", cartService.getCartTotal(sessionId));
        model.addAttribute("cartCount", cartCount);

        return "checkout/form";
    }

    /**
     * Process checkout order
     * Endpoint: POST /checkout
     */
    @PostMapping
    public String processCheckout(
            HttpSession session,
            @Valid @ModelAttribute("checkoutForm") CheckoutForm checkoutForm,
            BindingResult bindingResult,
            RedirectAttributes redirectAttributes) {
        String sessionId = session.getId();

        if (bindingResult.hasErrors()) {
            return "checkout/form";
        }

        try {
            // Create order
            Order order = orderService.createOrder(
                sessionId,
                checkoutForm.getCustomerName(),
                checkoutForm.getCustomerEmail(),
                checkoutForm.getCustomerPhone(),
                checkoutForm.getAddress()
            );

            redirectAttributes.addFlashAttribute("order", order);
            redirectAttributes.addFlashAttribute("message", "Order placed successfully!");

            return "redirect:/checkout/success/" + order.getId();

        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/checkout";
        }
    }

    /**
     * Display order confirmation
     * Endpoint: GET /checkout/success/{id}
     */
    @GetMapping("/success/{id}")
    public String orderSuccess(@PathVariable String id, Model model) {
        Order order = orderService.getOrderById(id);
        
        if (order == null) {
            return "redirect:/products?error=order_not_found";
        }

        model.addAttribute("order", order);
        return "checkout/success";
    }

    /**
     * Checkout form DTO
     */
    public static class CheckoutForm {
        
        @jakarta.validation.constraints.NotBlank(message = "Name is required")
        private String customerName;

        @jakarta.validation.constraints.NotBlank(message = "Email is required")
        @jakarta.validation.constraints.Email(message = "Invalid email format")
        private String customerEmail;

        @jakarta.validation.constraints.NotBlank(message = "Phone is required")
        @jakarta.validation.constraints.Pattern(regexp = "^[0-9+\\-\\s()]+$", message = "Invalid phone number")
        private String customerPhone;

        @jakarta.validation.constraints.NotBlank(message = "Address is required")
        private String address;

        // Getters and Setters
        public String getCustomerName() { return customerName; }
        public void setCustomerName(String customerName) { this.customerName = customerName; }
        
        public String getCustomerEmail() { return customerEmail; }
        public void setCustomerEmail(String customerEmail) { this.customerEmail = customerEmail; }
        
        public String getCustomerPhone() { return customerPhone; }
        public void setCustomerPhone(String customerPhone) { this.customerPhone = customerPhone; }
        
        public String getAddress() { return address; }
        public void setAddress(String address) { this.address = address; }
    }
}
