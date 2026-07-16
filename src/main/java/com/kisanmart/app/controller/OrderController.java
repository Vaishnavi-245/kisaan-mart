package com.kisanmart.app.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.kisanmart.app.dto.ApiResponseDto;
import com.kisanmart.app.dto.CheckoutRequestDto;
import com.kisanmart.app.dto.OrderResponseDto;
import com.kisanmart.app.service.OrderService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
@CrossOrigin("*")
public class OrderController {

    private final OrderService orderService;

    // Place order from checkout form
    @PostMapping
    public OrderResponseDto placeOrder(@RequestBody OrderResponseDto dto) {
        return orderService.placeOrder(dto);
    }

    // Get all orders (admin)
    @GetMapping
    public List<OrderResponseDto> getAllOrders() {
        return orderService.getAllOrders();
    }

    // Get single order
    @GetMapping("/{id}")
    public OrderResponseDto getOrder(@PathVariable Long id) {
        return orderService.getOrder(id);
    }

    // Update status (admin/farmer)
    @PutMapping("/{id}/status")
    public ResponseEntity<ApiResponseDto> updateStatus(@PathVariable Long id, @RequestParam String status) {
        orderService.updateStatus(id, status);
        return ResponseEntity.ok(new ApiResponseDto(true, "Status updated to " + status));
    }

    // Get orders by customer
    @GetMapping("/customer/{customerId}")
    public List<OrderResponseDto> getCustomerOrders(@PathVariable Long customerId) {
        return orderService.getCustomerOrders(customerId);
    }

    // Get orders by farmer
    @GetMapping("/farmer/{farmerId}")
    public List<OrderResponseDto> getFarmerOrders(@PathVariable Long farmerId) {
        return orderService.getFarmerOrders(farmerId);
    }
}
