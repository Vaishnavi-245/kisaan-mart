package com.kisanmart.app.service;

import java.util.List;

import com.kisanmart.app.dto.OrderResponseDto;

public interface OrderService {

	OrderResponseDto placeOrder(OrderResponseDto dto);

	List<OrderResponseDto> getCustomerOrders(Long customerId);

	List<OrderResponseDto> getFarmerOrders(Long farmerId);

	List<OrderResponseDto> getAllOrders();

	void updateStatus(Long orderId, String status);

	OrderResponseDto getOrder(Long orderId);
}
