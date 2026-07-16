package com.kisanmart.app.serviceImpl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.kisanmart.app.dto.OrderResponseDto;
import com.kisanmart.app.enumClass.OrderStatus;
import com.kisanmart.app.model.Customer;
import com.kisanmart.app.model.Order;
import com.kisanmart.app.repository.CustomerRepository;
import com.kisanmart.app.repository.OrderRepository;
import com.kisanmart.app.service.OrderService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;

    @Override
    public OrderResponseDto placeOrder(OrderResponseDto dto) {
        Customer customer = customerRepository.findById(dto.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        Order order = new Order();
        order.setCustomer(customer);
        // Accept totalAmount from frontend (Checkout sends totalAmount)
        Double amount = dto.getTotalAmount() != null ? dto.getTotalAmount() : dto.getAmount();
        order.setTotalAmount(amount);
        order.setPaymentMode(dto.getPaymentMode());
        order.setDeliveryAddress(dto.getDeliveryAddress());
        order.setOrderDate(LocalDateTime.now());
        order.setStatus(OrderStatus.PENDING);

        order = orderRepository.save(order);
        return convert(order);
    }

    @Override
    public List<OrderResponseDto> getCustomerOrders(Long customerId) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
        return orderRepository.findByCustomer(customer)
                .stream().map(this::convert).collect(Collectors.toList());
    }

    @Override
    public List<OrderResponseDto> getFarmerOrders(Long farmerId) {
        // Return all orders (could be filtered by farmer's products in a full implementation)
        return orderRepository.findByFarmer_Id(farmerId)
                .stream().map(this::convert).collect(Collectors.toList());
    }

    @Override
    public List<OrderResponseDto> getAllOrders() {
        return orderRepository.findAll()
                .stream().map(this::convert).collect(Collectors.toList());
    }

    @Override
    public void updateStatus(Long orderId, String status) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        order.setStatus(OrderStatus.valueOf(status.toUpperCase()));
        orderRepository.save(order);
    }

    @Override
    public OrderResponseDto getOrder(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        return convert(order);
    }

    private OrderResponseDto convert(Order order) {
        OrderResponseDto dto = new OrderResponseDto();
        dto.setId(order.getId());
        dto.setTotalAmount(order.getTotalAmount());
        dto.setAmount(order.getTotalAmount());   // duplicate alias for frontend
        dto.setPaymentMode(order.getPaymentMode());
        dto.setDeliveryAddress(order.getDeliveryAddress());
        dto.setStatus(order.getStatus() != null ? order.getStatus().name() : null);
        dto.setOrderDate(order.getOrderDate());

        if (order.getCustomer() != null) {
            dto.setCustomerId(order.getCustomer().getId());
            if (order.getCustomer().getUser() != null) {
                dto.setCustomerName(order.getCustomer().getUser().getFullName());
            }
        }
        return dto;
    }
}
