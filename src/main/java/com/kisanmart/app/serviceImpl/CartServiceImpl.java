package com.kisanmart.app.serviceImpl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.kisanmart.app.dto.CartItemDto;
import com.kisanmart.app.dto.CartRequestDto;
import com.kisanmart.app.model.Cart;
import com.kisanmart.app.model.CartItem;
import com.kisanmart.app.model.Customer;
import com.kisanmart.app.model.Product;
import com.kisanmart.app.repository.CartItemRepository;
import com.kisanmart.app.repository.CartRepository;
import com.kisanmart.app.repository.CustomerRepository;
import com.kisanmart.app.repository.ProductRepository;
import com.kisanmart.app.service.CartService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService {

    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;

    @Override
    public CartItemDto addToCart(CartItemDto dto) {
        Customer customer = customerRepository.findById(dto.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer not found"));
        Product product = productRepository.findById(dto.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        Cart cart = cartRepository.findByCustomerId(customer.getId())
                .orElseGet(() -> cartRepository.save(new Cart(null, customer)));

        CartItem cartItem = cartItemRepository
                .findByCartCustomerIdAndProductId(customer.getId(), product.getId())
                .orElseGet(() -> {
                    CartItem item = new CartItem();
                    item.setCart(cart);
                    item.setProduct(product);
                    item.setQuantity(0);
                    return item;
                });

        cartItem.setQuantity(cartItem.getQuantity() + dto.getQuantity());
        cartItem = cartItemRepository.save(cartItem);
        return convert(cartItem);
    }

    @Override
    public List<CartItemDto> getCartItems(Long customerId) {
        return cartItemRepository.findByCartCustomerId(customerId)
                .stream().map(this::convert).collect(Collectors.toList());
    }

    @Override
    public List<CartRequestDto> getCustomerCart(Long customerId) {
        return cartItemRepository.findByCartCustomerId(customerId).stream().map(item -> {
            CartRequestDto dto = new CartRequestDto();
            dto.setProductId(item.getProduct().getId());
            dto.setQuantity(item.getQuantity());
            return dto;
        }).collect(Collectors.toList());
    }

    @Override
    public void updateQuantity(Long cartItemId, Integer quantity) {
        CartItem item = cartItemRepository.findById(cartItemId)
                .orElseThrow(() -> new RuntimeException("Cart item not found"));
        if (quantity <= 0) {
            cartItemRepository.deleteById(cartItemId);
        } else {
            item.setQuantity(quantity);
            cartItemRepository.save(item);
        }
    }

    @Override
    public void removeFromCart(Long cartItemId) {
        cartItemRepository.deleteById(cartItemId);
    }

    @Override
    @Transactional
    public void clearCart(Long customerId) {
        cartItemRepository.deleteByCartCustomerId(customerId);
    }

    private CartItemDto convert(CartItem item) {
        Product product = item.getProduct();
        CartItemDto dto = new CartItemDto();
        dto.setId(item.getId());
        dto.setCustomerId(item.getCart().getCustomer().getId());
        dto.setProductId(product.getId());
        dto.setProductName(product.getProductName());
        dto.setImageUrl(product.getImageUrl());
        dto.setPrice(product.getPrice());
        dto.setQuantity(item.getQuantity());
        dto.setTotalPrice(product.getPrice() * item.getQuantity());
        return dto;
    }
}
