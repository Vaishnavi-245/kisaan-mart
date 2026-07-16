package com.kisanmart.app.serviceImpl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.kisanmart.app.dto.ProductRequestDto;
import com.kisanmart.app.dto.ProductResponseDto;
import com.kisanmart.app.model.Category;
import com.kisanmart.app.model.Farmer;
import com.kisanmart.app.model.Product;
import com.kisanmart.app.repository.CategoryRepository;
import com.kisanmart.app.repository.FarmerRepository;
import com.kisanmart.app.repository.ProductRepository;
import com.kisanmart.app.service.ProductService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final FarmerRepository farmerRepository;

    @Override
    public ProductRequestDto save(ProductRequestDto dto) {
        Product product = new Product();
        mapToEntity(dto, product);
        product.setApproved(true);
        product.setCreatedDate(LocalDateTime.now());
        product.setStock(dto.getQuantity());
        product = productRepository.save(product);
        return mapToRequestDto(product);
    }

    @Override
    public ProductRequestDto update(Long id, ProductRequestDto dto) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        mapToEntity(dto, product);
        product = productRepository.save(product);
        return mapToRequestDto(product);
    }

    @Override
    public void delete(Long id) {
        productRepository.deleteById(id);
    }

    @Override
    public ProductResponseDto getProductById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        return mapToResponseDto(product);
    }

    @Override
    public ProductRequestDto getById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        return mapToRequestDto(product);
    }

    @Override
    public List<ProductResponseDto> getApprovedProducts() {
        return productRepository.findByApprovedTrue()
                .stream().map(this::mapToResponseDto).collect(Collectors.toList());
    }

    @Override
    public List<ProductRequestDto> getAllProducts() {
        return productRepository.findByApprovedTrue()
                .stream().map(this::mapToRequestDto).collect(Collectors.toList());
    }

    @Override
    public List<ProductResponseDto> getAllProductsForAdmin() {
        return productRepository.findAll()
                .stream().map(this::mapToResponseDto).collect(Collectors.toList());
    }

    @Override
    public List<ProductResponseDto> getFarmerProducts(Long farmerId) {
        return productRepository.findByFarmerId(farmerId)
                .stream().map(this::mapToResponseDto).collect(Collectors.toList());
    }

    @Override
    public List<ProductResponseDto> getProductsByCategory(Long categoryId) {
        return productRepository.findByCategoryId(categoryId)
                .stream().map(this::mapToResponseDto).collect(Collectors.toList());
    }

    @Override
    public List<ProductResponseDto> searchProducts(String name) {
        return productRepository.findByProductNameContainingIgnoreCase(name)
                .stream().map(this::mapToResponseDto).collect(Collectors.toList());
    }

    @Override
    public void approveProduct(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        product.setApproved(true);
        productRepository.save(product);
    }

    @Override
    public void rejectProduct(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        product.setApproved(false);
        productRepository.save(product);
    }

    private void mapToEntity(ProductRequestDto dto, Product product) {
        product.setProductName(dto.getProductName());
        product.setDescription(dto.getDescription());
        product.setPrice(dto.getPrice());
        product.setQuantity(dto.getQuantity());
        product.setImageUrl(dto.getImageUrl());

        if (dto.getCategoryId() != null) {
            Category category = categoryRepository.findById(dto.getCategoryId())
                    .orElseThrow(() -> new RuntimeException("Category not found"));
            product.setCategory(category);
        }

        if (dto.getFarmerId() != null) {
            Farmer farmer = farmerRepository.findById(dto.getFarmerId())
                    .orElseThrow(() -> new RuntimeException("Farmer not found"));
            product.setFarmer(farmer);
        }
    }

    private ProductRequestDto mapToRequestDto(Product product) {
        ProductRequestDto dto = new ProductRequestDto();
        dto.setProductName(product.getProductName());
        dto.setDescription(product.getDescription());
        dto.setPrice(product.getPrice());
        dto.setQuantity(product.getQuantity());
        dto.setImageUrl(product.getImageUrl());
        dto.setCategoryId(product.getCategory() != null ? product.getCategory().getId() : null);
        dto.setFarmerId(product.getFarmer() != null ? product.getFarmer().getId() : null);
        return dto;
    }

    public ProductResponseDto mapToResponseDto(Product product) {
        ProductResponseDto dto = new ProductResponseDto();
        dto.setId(product.getId());
        dto.setProductName(product.getProductName());
        dto.setDescription(product.getDescription());
        dto.setPrice(product.getPrice());
        dto.setQuantity(product.getQuantity());
        dto.setStock(product.getStock());
        dto.setImageUrl(product.getImageUrl());
        dto.setApproved(product.getApproved());
        dto.setCreatedDate(product.getCreatedDate());

        if (product.getCategory() != null) {
            dto.setCategoryId(product.getCategory().getId());
            dto.setCategoryName(product.getCategory().getCategoryName());
        }

        if (product.getFarmer() != null) {
            dto.setFarmerId(product.getFarmer().getId());
            if (product.getFarmer().getUser() != null) {
                dto.setFarmerName(product.getFarmer().getUser().getFullName());
            }
        }
        return dto;
    }
}
