package com.example.demo.web;

import com.example.demo.domain.Category;
import com.example.demo.domain.Product;
import com.example.demo.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequiredArgsConstructor
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    private static final int PAGE_SIZE = 5;

    /**
     * Display products with search, filter, pagination, and sorting
     * Endpoint: GET /products
     */
    @GetMapping
    public String listProducts(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String category,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "id") String sort,
            @RequestParam(defaultValue = "asc") String direction,
            Model model) {

        String normalizedKeyword = (keyword == null || keyword.trim().isEmpty()) ? null : keyword.trim();
        String normalizedCategory = (category == null || category.trim().isEmpty()) ? null : category.trim();

        Page<Product> productPage;
        List<Category> categories = productService.getAllCategories();
        Map<String, String> categoryMap = categories.stream()
            .collect(Collectors.toMap(Category::getId, Category::getName));
        int size = PAGE_SIZE;

        // Handle search and filter combination
        if (normalizedKeyword != null && normalizedCategory != null) {
            // Both search and category filter
            productPage = productService.searchByKeywordAndCategory(
                normalizedKeyword, normalizedCategory, page, size, sort, direction);
        } else if (normalizedKeyword != null) {
            // Only search
            productPage = productService.searchProducts(normalizedKeyword, page, size);
        } else if (normalizedCategory != null) {
            // Only category filter
            productPage = productService.getProductsByCategory(normalizedCategory, page, size, sort, direction);
        } else {
            // No filters - show all with pagination and sorting
            productPage = productService.getAllProducts(page, size, sort, direction);
        }

        model.addAttribute("products", productPage.getContent());
        model.addAttribute("page", productPage);
        model.addAttribute("categories", categories);
        model.addAttribute("categoryMap", categoryMap);
        model.addAttribute("currentCategory", normalizedCategory);
        model.addAttribute("currentKeyword", normalizedKeyword);
        model.addAttribute("currentSort", sort);
        model.addAttribute("currentDirection", direction);
        model.addAttribute("currentPage", page);
        long pageStart = productPage.getTotalElements() == 0 ? 0 : (long) productPage.getNumber() * productPage.getSize() + 1;
        long pageEnd = Math.min((long) (productPage.getNumber() + 1) * productPage.getSize(), productPage.getTotalElements());
        model.addAttribute("pageStart", pageStart);
        model.addAttribute("pageEnd", pageEnd);

        return "products/list";
    }

    /**
     * Search products by keyword (legacy endpoint for form submission)
     * Endpoint: GET /products/search
     */
    @GetMapping("/search")
    public String searchProducts(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "0") int page,
            Model model) {

        return listProducts(keyword, null, page, "id", "asc", model);
    }

    /**
     * View product details
     * Endpoint: GET /products/{id}
     */
    @GetMapping("/{id}")
    public String viewProduct(@PathVariable String id, Model model) {
        Product product = productService.getProductById(id);
        Category category = productService.getCategoryById(product.getCategoryId());
        model.addAttribute("product", product);
        model.addAttribute("category", category);
        return "products/view";
    }
}
