package com.kisanmart.app.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kisanmart.app.model.CartItem;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {

	List<CartItem> findByCartCustomerId(Long customerId);

	Optional<CartItem> findByCartCustomerIdAndProductId(Long customerId, Long productId);

	void deleteByCartCustomerId(Long customerId);
}
