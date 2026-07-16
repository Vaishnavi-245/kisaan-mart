package com.kisanmart.app.service;

import java.util.List;

import com.kisanmart.app.dto.ProductRequestDto;
import com.kisanmart.app.dto.ProductResponseDto;

public interface ProductService {

    ProductRequestDto save(ProductRequestDto dto);

    ProductRequestDto update(Long id, ProductRequestDto dto);

    void delete(Long id);

    ProductResponseDto getProductById(Long id);

    // Legacy - kept for backward compatibility
    ProductRequestDto getById(Long id);

    List<ProductResponseDto> getApprovedProducts();

    // Legacy - kept for backward compatibility
    List<ProductRequestDto> getAllProducts();

    List<ProductResponseDto> getAllProductsForAdmin();

    List<ProductResponseDto> getFarmerProducts(Long farmerId);

    List<ProductResponseDto> getProductsByCategory(Long categoryId);

    List<ProductResponseDto> searchProducts(String name);

    void approveProduct(Long id);

    void rejectProduct(Long id);
}
