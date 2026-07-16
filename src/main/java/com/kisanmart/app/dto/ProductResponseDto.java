package com.kisanmart.app.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductResponseDto {

    private Long id;
    private String productName;
    private String description;
    private Double price;
    private Integer quantity;
    private Integer stock;
    private String imageUrl;
    private LocalDateTime createdDate;

    private Long categoryId;
    private String categoryName;

    private Long farmerId;
    private String farmerName;

    private Boolean approved;

    // Computed field for admin product list
    public String getStatus() {
        if (approved == null) return "PENDING";
        return approved ? "APPROVED" : "PENDING";
    }
}
