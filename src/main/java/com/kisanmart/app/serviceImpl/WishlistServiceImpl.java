package com.kisanmart.app.serviceImpl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.kisanmart.app.dto.WishlistItemDto;
import com.kisanmart.app.model.Customer;
import com.kisanmart.app.model.Product;
import com.kisanmart.app.model.Wishlist;
import com.kisanmart.app.repository.CustomerRepository;
import com.kisanmart.app.repository.ProductRepository;
import com.kisanmart.app.repository.WishlistRepository;
import com.kisanmart.app.service.WishlistService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class WishlistServiceImpl implements WishlistService {

    private final WishlistRepository wishlistRepository;
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;

    @Override
    public void add(WishlistItemDto dto) {
        Customer customer = customerRepository.findById(dto.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer not found"));
        Product product = productRepository.findById(dto.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        // Avoid duplicates
        boolean exists = wishlistRepository.existsByCustomerIdAndProductId(customer.getId(), product.getId());
        if (!exists) {
            Wishlist wishlist = new Wishlist();
            wishlist.setCustomer(customer);
            wishlist.setProduct(product);
            wishlistRepository.save(wishlist);
        }
    }

    @Override
    public List<WishlistItemDto> getByCustomer(Long customerId) {
        return wishlistRepository.findByCustomerId(customerId)
                .stream().map(this::convert).collect(Collectors.toList());
    }

    @Override
    public void remove(Long id) {
        wishlistRepository.deleteById(id);
    }

    private WishlistItemDto convert(Wishlist w) {
        WishlistItemDto dto = new WishlistItemDto();
        dto.setId(w.getId());
        dto.setCustomerId(w.getCustomer().getId());
        dto.setProductId(w.getProduct().getId());
        dto.setProductName(w.getProduct().getProductName());
        dto.setImageUrl(w.getProduct().getImageUrl());
        dto.setPrice(w.getProduct().getPrice());
        if (w.getProduct().getCategory() != null) {
            dto.setCategoryName(w.getProduct().getCategory().getCategoryName());
        }
        return dto;
    }
}
