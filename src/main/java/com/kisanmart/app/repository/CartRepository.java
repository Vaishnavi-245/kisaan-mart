package com.kisanmart.app.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kisanmart.app.model.Cart;

public interface CartRepository extends JpaRepository<Cart, Long> {

	Optional<Cart> findByCustomerId(Long customerId);

	void deleteByCustomerId(Long customerId);
}
