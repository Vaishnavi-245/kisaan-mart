package com.kisanmart.app.service;

import com.kisanmart.app.dto.AdminDashboardDto;
import com.kisanmart.app.dto.FarmerDashboardDto;

public interface DashboardService {

    AdminDashboardDto getAdminDashboard();

    FarmerDashboardDto getFarmerDashboard(Long farmerId);
}
