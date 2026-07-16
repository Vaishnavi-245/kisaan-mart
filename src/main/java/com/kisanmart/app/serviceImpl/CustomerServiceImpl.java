package com.kisanmart.app.serviceImpl;

import org.springframework.stereotype.Service;

import com.kisanmart.app.dto.CustomerProfileDto;
import com.kisanmart.app.model.Customer;
import com.kisanmart.app.model.User;
import com.kisanmart.app.repository.CustomerRepository;
import com.kisanmart.app.service.CustomerService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    @Override
    public CustomerProfileDto getProfile(Long customerId) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
        return convert(customer);
    }

    @Override
    public void updateProfile(Long customerId, CustomerProfileDto dto) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        customer.setAddress(dto.getAddress());

        if (customer.getUser() != null) {
            User user = customer.getUser();
            if (dto.getFullName() != null) user.setFullName(dto.getFullName());
            if (dto.getMobile() != null) user.setMobile(dto.getMobile());
        }

        customerRepository.save(customer);
    }

    private CustomerProfileDto convert(Customer customer) {
        CustomerProfileDto dto = new CustomerProfileDto();
        dto.setId(customer.getId());
        dto.setAddress(customer.getAddress());
        if (customer.getUser() != null) {
            dto.setFullName(customer.getUser().getFullName());
            dto.setEmail(customer.getUser().getEmail());
            dto.setMobile(customer.getUser().getMobile());
        }
        return dto;
    }
}
