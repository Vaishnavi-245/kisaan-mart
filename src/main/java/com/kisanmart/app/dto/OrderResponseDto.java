package com.kisanmart.app.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderResponseDto {

    private Long id;
    private Long customerId;
    private String customerName;   // Used by admin/farmer order lists

    private Double totalAmount;
    private Double amount;         // Alias – frontend uses both names

    private String paymentMode;
    private String deliveryAddress;
    private String status;
    private LocalDateTime orderDate;
}
