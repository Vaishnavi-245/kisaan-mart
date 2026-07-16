package com.kisanmart.app.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.kisanmart.app.dto.AdminDashboardDto;
import com.kisanmart.app.dto.ApiResponseDto;
import com.kisanmart.app.dto.ProductResponseDto;
import com.kisanmart.app.dto.UserDto;
import com.kisanmart.app.service.DashboardService;
import com.kisanmart.app.service.ProductService;
import com.kisanmart.app.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
@CrossOrigin("*")
public class AdminController {

    private final DashboardService dashboardService;
    private final UserService userService;
    private final ProductService productService;

    // ─── Dashboard ─────────────────────────────────────────────────────────────
    @GetMapping("/dashboard")
    public AdminDashboardDto getDashboard() {
        return dashboardService.getAdminDashboard();
    }

    // ─── Farmers ───────────────────────────────────────────────────────────────
    @GetMapping("/farmers")
    public List<UserDto> getAllFarmers() {
        return userService.getAllFarmers();
    }

    @PutMapping("/farmers/{id}/activate")
    public ResponseEntity<ApiResponseDto> activateFarmer(@PathVariable Long id) {
        userService.activateFarmer(id);
        return ResponseEntity.ok(new ApiResponseDto(true, "Farmer activated successfully"));
    }

    @PutMapping("/farmers/{id}/deactivate")
    public ResponseEntity<ApiResponseDto> deactivateFarmer(@PathVariable Long id) {
        userService.deactivateFarmer(id);
        return ResponseEntity.ok(new ApiResponseDto(true, "Farmer deactivated successfully"));
    }

    // Also support the /status endpoint the frontend uses
    @PutMapping("/farmers/{id}/status")
    public ResponseEntity<ApiResponseDto> updateFarmerStatus(@PathVariable Long id, @RequestBody java.util.Map<String, String> body) {
        String status = body.get("status");
        if ("ACTIVE".equalsIgnoreCase(status)) {
            userService.activateFarmer(id);
        } else {
            userService.deactivateFarmer(id);
        }
        return ResponseEntity.ok(new ApiResponseDto(true, "Farmer status updated"));
    }

    // ─── Customers ─────────────────────────────────────────────────────────────
    @GetMapping("/customers")
    public List<UserDto> getAllCustomers() {
        return userService.getAllCustomers();
    }

    @PutMapping("/customers/{id}/block")
    public ResponseEntity<ApiResponseDto> blockCustomer(@PathVariable Long id) {
        userService.blockCustomer(id);
        return ResponseEntity.ok(new ApiResponseDto(true, "Customer blocked"));
    }

    @PutMapping("/customers/{id}/unblock")
    public ResponseEntity<ApiResponseDto> unblockCustomer(@PathVariable Long id) {
        userService.unblockCustomer(id);
        return ResponseEntity.ok(new ApiResponseDto(true, "Customer unblocked"));
    }

    // ─── Products ──────────────────────────────────────────────────────────────
    @GetMapping("/products")
    public List<ProductResponseDto> getAllProductsForAdmin() {
        return productService.getAllProductsForAdmin();
    }

    @PutMapping("/products/{id}/approve")
    public ResponseEntity<ApiResponseDto> approveProduct(@PathVariable Long id) {
        productService.approveProduct(id);
        return ResponseEntity.ok(new ApiResponseDto(true, "Product approved"));
    }

    @PutMapping("/products/{id}/reject")
    public ResponseEntity<ApiResponseDto> rejectProduct(@PathVariable Long id) {
        productService.rejectProduct(id);
        return ResponseEntity.ok(new ApiResponseDto(true, "Product rejected"));
    }
}
