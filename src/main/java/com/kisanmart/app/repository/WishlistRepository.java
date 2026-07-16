package com.kisanmart.app.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kisanmart.app.model.Wishlist;

public interface WishlistRepository extends JpaRepository<Wishlist, Long> {

    List<Wishlist> findByCustomerId(Long customerId);

    boolean existsByCustomerIdAndProductId(Long customerId, Long productId);

    void deleteByCustomerIdAndProductId(Long customerId, Long productId);
}
