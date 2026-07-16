package com.kisanmart.app.service;

import java.util.List;

import com.kisanmart.app.dto.CartItemDto;
import com.kisanmart.app.dto.CartRequestDto;

public interface CartService {

    CartItemDto addToCart(CartItemDto dto);

    List<CartItemDto> getCartItems(Long customerId);

    // Legacy
    List<CartRequestDto> getCustomerCart(Long customerId);

    void updateQuantity(Long cartItemId, Integer quantity);

    void removeFromCart(Long cartItemId);

    void clearCart(Long customerId);
}
