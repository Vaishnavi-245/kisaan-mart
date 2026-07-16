package com.kisanmart.app.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.kisanmart.app.dto.ApiResponseDto;
import com.kisanmart.app.dto.CustomerProfileDto;
import com.kisanmart.app.dto.OrderResponseDto;
import com.kisanmart.app.dto.UserDto;
import com.kisanmart.app.service.CustomerService;
import com.kisanmart.app.service.OrderService;
import com.kisanmart.app.service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/customer")
@RequiredArgsConstructor
@CrossOrigin("*")
public class CustomerController {

    private final UserService userService;
    private final OrderService orderService;
    private final CustomerService customerService;

    // ─── Profile ───────────────────────────────────────────────────────────────
    @GetMapping("/{id}")
    public UserDto getById(@PathVariable Long id) {
        return userService.getById(id);
    }

    @GetMapping("/profile")
    public CustomerProfileDto getProfile(@RequestParam(defaultValue = "1") Long customerId) {
        return customerService.getProfile(customerId);
    }

    @PutMapping("/profile")
    public ResponseEntity<ApiResponseDto> updateProfile(@RequestParam(defaultValue = "1") Long customerId,
                                                        @RequestBody CustomerProfileDto dto) {
        customerService.updateProfile(customerId, dto);
        return ResponseEntity.ok(new ApiResponseDto(true, "Profile updated successfully"));
    }

    // ─── Orders ────────────────────────────────────────────────────────────────
    @GetMapping("/orders")
    public List<OrderResponseDto> getOrders(@RequestParam(defaultValue = "1") Long customerId) {
        return orderService.getCustomerOrders(customerId);
    }

    @PutMapping("/orders/{orderId}/cancel")
    public ResponseEntity<ApiResponseDto> cancelOrder(@PathVariable Long orderId) {
        orderService.updateStatus(orderId, "CANCELLED");
        return ResponseEntity.ok(new ApiResponseDto(true, "Order cancelled successfully"));
    }
}
