package com.kisanmart.app.service;

import com.kisanmart.app.dto.FarmerProfileDto;

public interface FarmerService {

    FarmerProfileDto getProfile(Long farmerId);

    void updateProfile(Long farmerId, FarmerProfileDto dto);
}
