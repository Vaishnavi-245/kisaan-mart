package com.kisanmart.app.service;

import java.util.List;

import com.kisanmart.app.dto.UserDto;

public interface UserService {

	UserDto register(UserDto dto);

	UserDto getById(Long id);

	List<UserDto> getAllFarmers();

	List<UserDto> getAllCustomers();

	void activateFarmer(Long id);

	void deactivateFarmer(Long id);

	void blockCustomer(Long id);

	void unblockCustomer(Long id);
}
