package com.kisanmart.app.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.kisanmart.app.dto.ApiResponseDto;
import com.kisanmart.app.dto.WishlistItemDto;
import com.kisanmart.app.service.WishlistService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/wishlist")
@RequiredArgsConstructor
@CrossOrigin("*")
public class WishlistController {

    private final WishlistService wishlistService;

    @PostMapping
    public ResponseEntity<ApiResponseDto> addToWishlist(@RequestBody WishlistItemDto dto) {
        wishlistService.add(dto);
        return ResponseEntity.ok(new ApiResponseDto(true, "Added to wishlist"));
    }

    @GetMapping("/{customerId}")
    public List<WishlistItemDto> getWishlist(@PathVariable Long customerId) {
        return wishlistService.getByCustomer(customerId);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponseDto> remove(@PathVariable Long id) {
        wishlistService.remove(id);
        return ResponseEntity.ok(new ApiResponseDto(true, "Removed from wishlist"));
    }
}
