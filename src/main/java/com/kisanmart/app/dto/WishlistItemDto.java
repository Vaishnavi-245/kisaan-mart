package com.kisanmart.app.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class WishlistItemDto {

    private Long id;
    private Long customerId;
    private Long productId;
    private String productName;
    private String imageUrl;
    private Double price;
    private String categoryName;
}
