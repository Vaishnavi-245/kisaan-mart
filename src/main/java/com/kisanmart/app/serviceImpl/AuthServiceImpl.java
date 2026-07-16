package com.kisanmart.app.serviceImpl;

import org.springframework.stereotype.Service;

import com.kisanmart.app.dto.LoginRequestDto;
import com.kisanmart.app.dto.LoginResponseDto;
import com.kisanmart.app.dto.UserDto;
import com.kisanmart.app.enumClass.Role;
import com.kisanmart.app.model.Customer;
import com.kisanmart.app.model.Farmer;
import com.kisanmart.app.model.User;
import com.kisanmart.app.repository.CustomerRepository;
import com.kisanmart.app.repository.FarmerRepository;
import com.kisanmart.app.repository.UserRepository;
import com.kisanmart.app.service.AuthService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final CustomerRepository customerRepository;
    private final FarmerRepository farmerRepository;

    @Override
    public UserDto register(UserDto dto) {
        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        User user = new User();
        user.setFullName(dto.getFullName());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        user.setMobile(dto.getMobile());
        user.setRole(dto.getRole());
        user.setActive(true);
        user.setBlocked(false);
        user = userRepository.save(user);

        // Auto-create Customer or Farmer profile
        if (Role.CUSTOMER.equals(dto.getRole())) {
            Customer customer = new Customer();
            customer.setUser(user);
            customerRepository.save(customer);
        } else if (Role.FARMER.equals(dto.getRole())) {
            Farmer farmer = new Farmer();
            farmer.setUser(user);
            farmer.setTotalEarnings(0.0);
            farmerRepository.save(farmer);
        }

        dto.setId(user.getId());
        return dto;
    }

    @Override
    public LoginResponseDto login(LoginRequestDto dto) {
        User user = userRepository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid Email"));

        if (!user.getPassword().equals(dto.getPassword())) {
            throw new RuntimeException("Invalid Password");
        }

        if (Boolean.TRUE.equals(user.getBlocked())) {
            throw new RuntimeException("Your account has been blocked");
        }

        // Get the linked profile id (customer/farmer)
        Long profileId = null;
        if (Role.CUSTOMER.equals(user.getRole())) {
            profileId = customerRepository.findByUserId(user.getId())
                    .map(c -> c.getId()).orElse(user.getId());
        } else if (Role.FARMER.equals(user.getRole())) {
            profileId = farmerRepository.findById(user.getId())
                    .map(f -> f.getId()).orElse(user.getId());
        }

        return new LoginResponseDto(
            profileId != null ? profileId : user.getId(),
            user.getFullName(),
            user.getEmail(),
            user.getRole()
        );
    }
}
