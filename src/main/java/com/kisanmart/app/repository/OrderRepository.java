package com.kisanmart.app.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.kisanmart.app.enumClass.OrderStatus;
import com.kisanmart.app.model.Customer;
import com.kisanmart.app.model.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {

	List<Order> findByCustomer(Customer customer);

	List<Order> findByStatus(OrderStatus status);

	@Query("SELECT COALESCE(SUM(o.totalAmount),0) FROM Order o")
	Double getTotalRevenue();

	@Query("SELECT COALESCE(SUM(o.totalAmount),0) FROM Order o WHERE o.orderDate >= :startDate AND o.orderDate < :endDate")
	Double getTodaySales(LocalDateTime startDate,
	                     LocalDateTime endDate);

	@Query("SELECT COALESCE(SUM(o.totalAmount),0) FROM Order o WHERE o.orderDate >= :startDate AND o.orderDate < :endDate")
	Double getMonthlySales(LocalDateTime startDate,
	                       LocalDateTime endDate);
	long count();
	
    List<Order> findByFarmer_Id(Long farmerId);
}
