package com.kisanmart.app.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SalesReportDto {

    private Double todaySales;

    private Double monthlySales;

    private Double totalRevenue;

    private Long totalOrders;
}
