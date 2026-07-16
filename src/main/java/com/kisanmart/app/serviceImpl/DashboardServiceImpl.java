package com.kisanmart.app.serviceImpl;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.kisanmart.app.dto.AdminDashboardDto;
import com.kisanmart.app.dto.FarmerDashboardDto;
import com.kisanmart.app.enumClass.Role;
import com.kisanmart.app.model.Farmer;
import com.kisanmart.app.repository.FarmerRepository;
import com.kisanmart.app.repository.OrderRepository;
import com.kisanmart.app.repository.ProductRepository;
import com.kisanmart.app.repository.UserRepository;
import com.kisanmart.app.service.DashboardService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DashboardServiceImpl implements DashboardService {

	private final UserRepository userRepository;
	private final ProductRepository productRepository;
	private final OrderRepository orderRepository;
	private final FarmerRepository farmerRepository;

	@Override
	public AdminDashboardDto getAdminDashboard() {
		AdminDashboardDto dto = new AdminDashboardDto();
		dto.setTotalFarmers(userRepository.countByRole(Role.FARMER));
		dto.setTotalCustomers(userRepository.countByRole(Role.CUSTOMER));
		dto.setTotalProducts(productRepository.count());
		dto.setTotalOrders(orderRepository.count());
		dto.setRevenue(orderRepository.getTotalRevenue());

		LocalDate today = LocalDate.now();
		LocalDateTime startOfDay = today.atStartOfDay();
		LocalDateTime startOfNextDay = today.plusDays(1).atStartOfDay();
		dto.setTodaySales(orderRepository.getTodaySales(startOfDay, startOfNextDay));

		LocalDate firstOfMonth = today.withDayOfMonth(1);
		LocalDateTime startOfMonth = firstOfMonth.atStartOfDay();
		LocalDateTime startOfNextMonth = firstOfMonth.plusMonths(1).atStartOfDay();
		dto.setMonthlySales(orderRepository.getMonthlySales(startOfMonth, startOfNextMonth));

		return dto;
	}

	@Override
	public FarmerDashboardDto getFarmerDashboard(Long farmerId) {
		FarmerDashboardDto dto = new FarmerDashboardDto();
		dto.setTotalProducts(productRepository.countProductsByFarmer(farmerId));
		dto.setTotalOrders(orderRepository.count());

		// Farmer earnings from their farmer record
		Farmer farmer = farmerRepository.findById(farmerId).orElse(null);
		dto.setTotalEarnings(farmer != null && farmer.getTotalEarnings() != null ? farmer.getTotalEarnings() : 0.0);

		// Monthly sales - reuse the general monthly query as an approximation
		LocalDate today = LocalDate.now();
		LocalDate firstOfMonth = today.withDayOfMonth(1);
		LocalDateTime startOfMonth = firstOfMonth.atStartOfDay();
		LocalDateTime startOfNextMonth = firstOfMonth.plusMonths(1).atStartOfDay();
		dto.setMonthlySales(orderRepository.getMonthlySales(startOfMonth, startOfNextMonth));

		return dto;
	}

}
