package com.kisanmart.app.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class WishlistDto {

    private Long id;

    private Long customerId;

    private Long productId;

    private String productName;

    private String categoryName;

    private Double price;

    private String imageUrl;
}
