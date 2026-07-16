package com.kisanmart.app.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.kisanmart.app.dto.ApiResponseDto;
import com.kisanmart.app.dto.CartItemDto;
import com.kisanmart.app.dto.CartRequestDto;
import com.kisanmart.app.service.CartService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
@CrossOrigin("*")
public class CartController {

    private final CartService cartService;

    // Add to cart
    @PostMapping("/add")
    public CartItemDto addToCart(@RequestBody CartItemDto dto) {
        return cartService.addToCart(dto);
    }

    // Get cart by customerId
    @GetMapping("/{customerId}")
    public List<CartItemDto> getCart(@PathVariable Long customerId) {
        return cartService.getCartItems(customerId);
    }

    // Update quantity
    @PutMapping("/{cartItemId}")
    public ResponseEntity<ApiResponseDto> updateQuantity(@PathVariable Long cartItemId,
                                                          @RequestBody java.util.Map<String, Integer> body) {
        cartService.updateQuantity(cartItemId, body.get("quantity"));
        return ResponseEntity.ok(new ApiResponseDto(true, "Quantity updated"));
    }

    // Remove item
    @DeleteMapping("/{cartItemId}")
    public ResponseEntity<ApiResponseDto> removeItem(@PathVariable Long cartItemId) {
        cartService.removeFromCart(cartItemId);
        return ResponseEntity.ok(new ApiResponseDto(true, "Item removed"));
    }

    // Clear entire cart
    @DeleteMapping("/clear/{customerId}")
    public ResponseEntity<ApiResponseDto> clearCart(@PathVariable Long customerId) {
        cartService.clearCart(customerId);
        return ResponseEntity.ok(new ApiResponseDto(true, "Cart cleared"));
    }
}
