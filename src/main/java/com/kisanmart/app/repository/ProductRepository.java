package com.kisanmart.app.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.kisanmart.app.model.Farmer;
import com.kisanmart.app.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByFarmer(Farmer farmer);

    List<Product> findByFarmerId(Long farmerId);

    List<Product> findByApprovedTrue();

    List<Product> findByApprovedFalse();

    List<Product> findByCategoryId(Long categoryId);

    List<Product> findByProductNameContainingIgnoreCase(String name);

    long countByApprovedTrue();

    @Query("SELECT COUNT(p) FROM Product p WHERE p.farmer.id = :farmerId")
    long countProductsByFarmer(Long farmerId);

    @Query("SELECT COALESCE(SUM(oi.quantity),0) FROM OrderItem oi WHERE oi.product.farmer.id = :farmerId")
    Long totalProductsSold(Long farmerId);

    @Query("SELECT COALESCE(SUM(o.totalAmount),0) FROM Order o")
    Double getTotalRevenue();

    @Query("SELECT COUNT(o) FROM Order o")
    long getTotalOrders();
}
