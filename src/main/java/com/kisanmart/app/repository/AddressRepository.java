package com.kisanmart.app.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kisanmart.app.model.Address;

public interface AddressRepository extends JpaRepository<Address, Long> {

	List<Address> findByCustomerId(Long customerId);
}
