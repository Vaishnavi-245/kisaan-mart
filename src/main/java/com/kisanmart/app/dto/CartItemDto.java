package com.kisanmart.app.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CartItemDto {

    private Long id;

    private Long customerId;

    private Long productId;
    private String productName;

    private String imageUrl;

    private Double price;
    private Integer quantity;

    private Double totalPrice;
}
