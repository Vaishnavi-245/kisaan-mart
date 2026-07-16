package com.kisanmart.app.repository;


import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.kisanmart.app.enumClass.Role;
import com.kisanmart.app.model.User;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);

    List<User> findByRole(Role role);

    long countByRole(Role role);

    @Query("SELECT COUNT(u) FROM User u WHERE u.role='FARMER'")
    long getTotalFarmers();

    @Query("SELECT COUNT(u) FROM User u WHERE u.role='CUSTOMER'")
    long getTotalCustomers();
}
