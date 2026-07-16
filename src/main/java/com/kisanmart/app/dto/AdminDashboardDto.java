package com.kisanmart.app.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AdminDashboardDto {

    private Long totalFarmers;
    private Long totalCustomers;
    private Long totalProducts;
    private Long totalOrders;

    private Double todaySales;
    private Double monthlySales;
    private Double revenue;
}
