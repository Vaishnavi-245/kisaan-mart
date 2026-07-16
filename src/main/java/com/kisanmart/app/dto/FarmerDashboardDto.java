package com.kisanmart.app.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FarmerDashboardDto {

    private Long totalProducts;
    private Long totalOrders;

    private Double totalEarnings;
    private Double monthlySales;
}
