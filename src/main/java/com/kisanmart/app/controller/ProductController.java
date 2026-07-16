package com.kisanmart.app.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.kisanmart.app.dto.ProductResponseDto;
import com.kisanmart.app.service.ProductService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
@CrossOrigin("*")
public class ProductController {

    private final ProductService productService;

    // All approved products (for customers/home)
    @GetMapping
    public List<ProductResponseDto> getAllProducts() {
        return productService.getApprovedProducts();
    }

    // Single product by id
    @GetMapping("/{id}")
    public ProductResponseDto getProduct(@PathVariable Long id) {
        return productService.getProductById(id);
    }

    // Products by category
    @GetMapping("/category/{categoryId}")
    public List<ProductResponseDto> getByCategory(@PathVariable Long categoryId) {
        return productService.getProductsByCategory(categoryId);
    }

    // Search products by name
    @GetMapping("/search")
    public List<ProductResponseDto> search(@RequestParam String name) {
        return productService.searchProducts(name);
    }
}
