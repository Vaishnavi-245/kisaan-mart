package com.kisanmart.app.serviceImpl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.kisanmart.app.dto.UserDto;
import com.kisanmart.app.enumClass.Role;
import com.kisanmart.app.model.User;
import com.kisanmart.app.repository.UserRepository;
import com.kisanmart.app.service.UserService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public UserDto getById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return convert(user);
    }

    @Override
    public List<UserDto> getAllFarmers() {
        return userRepository.findByRole(Role.FARMER)
                .stream().map(this::convert).collect(Collectors.toList());
    }

    @Override
    public List<UserDto> getAllCustomers() {
        return userRepository.findByRole(Role.CUSTOMER)
                .stream().map(this::convert).collect(Collectors.toList());
    }

    @Override
    public void activateFarmer(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        user.setActive(true);
        userRepository.save(user);
    }

    @Override
    public void deactivateFarmer(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        user.setActive(false);
        userRepository.save(user);
    }

    @Override
    public void blockCustomer(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        user.setBlocked(true);
        userRepository.save(user);
    }

    @Override
    public void unblockCustomer(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        user.setBlocked(false);
        userRepository.save(user);
    }

    private UserDto convert(User user) {
        UserDto dto = new UserDto();
        dto.setId(user.getId());
        dto.setFullName(user.getFullName());
        dto.setEmail(user.getEmail());
        dto.setMobile(user.getMobile());
        dto.setRole(user.getRole());
        dto.setActive(user.getActive());
        dto.setBlocked(user.getBlocked());
        return dto;
    }

	@Override
	public UserDto register(UserDto dto) {
		// TODO Auto-generated method stub
		return null;
	}
}
