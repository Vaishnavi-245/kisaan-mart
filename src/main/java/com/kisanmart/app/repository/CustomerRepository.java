package com.kisanmart.app.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kisanmart.app.model.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

	Optional<Customer> findByUserId(Long userId);
}
