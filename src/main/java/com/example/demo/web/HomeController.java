package com.example.demo.web;

import com.example.demo.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class HomeController {

    private final CartService cartService;

    /**
     * Home page - redirect to products
     */
    @GetMapping("/")
    public String home() {
        return "redirect:/products";
    }

    /**
     * About page
     */
    @GetMapping("/about")
    public String about() {
        return "about";
    }
}
