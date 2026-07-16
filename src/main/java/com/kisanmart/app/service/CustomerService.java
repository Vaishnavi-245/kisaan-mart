package com.kisanmart.app.service;

import com.kisanmart.app.dto.CustomerProfileDto;

public interface CustomerService {

    CustomerProfileDto getProfile(Long customerId);

    void updateProfile(Long customerId, CustomerProfileDto dto);
}
