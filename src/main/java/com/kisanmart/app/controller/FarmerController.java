package com.kisanmart.app.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.kisanmart.app.dto.ApiResponseDto;
import com.kisanmart.app.dto.FarmerDashboardDto;
import com.kisanmart.app.dto.FarmerProfileDto;
import com.kisanmart.app.dto.OrderResponseDto;
import com.kisanmart.app.dto.ProductRequestDto;
import com.kisanmart.app.dto.ProductResponseDto;
import com.kisanmart.app.service.DashboardService;
import com.kisanmart.app.service.FarmerService;
import com.kisanmart.app.service.OrderService;
import com.kisanmart.app.service.ProductService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/farmer")
@RequiredArgsConstructor
@CrossOrigin("*")
public class FarmerController {

    private final ProductService productService;
    private final OrderService orderService;
    private final DashboardService dashboardService;
    private final FarmerService farmerService;

    // ─── Dashboard ─────────────────────────────────────────────────────────────
    @GetMapping("/dashboard")
    public FarmerDashboardDto getFarmerDashboard(@RequestParam(defaultValue = "1") Long farmerId) {
        return dashboardService.getFarmerDashboard(farmerId);
    }

    // ─── Products ──────────────────────────────────────────────────────────────
    @PostMapping("/products")
    public ProductRequestDto addProduct(@RequestBody ProductRequestDto dto) {
        return productService.save(dto);
    }

    @GetMapping("/products/{farmerId}")
    public List<ProductResponseDto> getFarmerProducts(@PathVariable Long farmerId) {
        return productService.getFarmerProducts(farmerId);
    }

    @PutMapping("/products/{id}")
    public ProductRequestDto updateProduct(@PathVariable Long id, @RequestBody ProductRequestDto dto) {
        return productService.update(id, dto);
    }

    @DeleteMapping("/products/{id}")
    public ResponseEntity<ApiResponseDto> deleteProduct(@PathVariable Long id) {
        productService.delete(id);
        return ResponseEntity.ok(new ApiResponseDto(true, "Product deleted successfully"));
    }

    // ─── Orders ────────────────────────────────────────────────────────────────
    @GetMapping("/orders")
    public List<OrderResponseDto> getFarmerOrders(@RequestParam(defaultValue = "1") Long farmerId) {
        return orderService.getFarmerOrders(farmerId);
    }

    @PutMapping("/orders/{id}")
    public ResponseEntity<ApiResponseDto> updateOrderStatus(@PathVariable Long id, @RequestBody java.util.Map<String, String> body) {
        orderService.updateStatus(id, body.get("status"));
        return ResponseEntity.ok(new ApiResponseDto(true, "Order status updated"));
    }

    // ─── Profile ───────────────────────────────────────────────────────────────
    @GetMapping("/profile")
    public FarmerProfileDto getProfile(@RequestParam(defaultValue = "1") Long farmerId) {
        return farmerService.getProfile(farmerId);
    }

    @PutMapping("/profile")
    public ResponseEntity<ApiResponseDto> updateProfile(@RequestParam(defaultValue = "1") Long farmerId,
                                                        @RequestBody FarmerProfileDto dto) {
        farmerService.updateProfile(farmerId, dto);
        return ResponseEntity.ok(new ApiResponseDto(true, "Profile updated successfully"));
    }
}
