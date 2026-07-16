package com.kisanmart.app.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kisanmart.app.model.Farmer;

public interface FarmerRepository extends JpaRepository<Farmer, Long> {

//	Optional<Farmer> findByUserId(Long userId);
}
