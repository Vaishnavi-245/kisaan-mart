package com.kisanmart.app.serviceImpl;

import org.springframework.stereotype.Service;

import com.kisanmart.app.dto.FarmerProfileDto;
import com.kisanmart.app.model.Farmer;
import com.kisanmart.app.model.User;
import com.kisanmart.app.repository.FarmerRepository;
import com.kisanmart.app.service.FarmerService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FarmerServiceImpl implements FarmerService {

    private final FarmerRepository farmerRepository;

    @Override
    public FarmerProfileDto getProfile(Long farmerId) {
        Farmer farmer = farmerRepository.findById(farmerId)
                .orElseThrow(() -> new RuntimeException("Farmer not found"));
        return convert(farmer);
    }

    @Override
    public void updateProfile(Long farmerId, FarmerProfileDto dto) {
        Farmer farmer = farmerRepository.findById(farmerId)
                .orElseThrow(() -> new RuntimeException("Farmer not found"));

        farmer.setFarmName(dto.getFarmName());
        farmer.setFarmLocation(dto.getFarmLocation());
        farmer.setBankAccountNumber(dto.getBankAccountNumber());
        farmer.setIfscCode(dto.getIfscCode());

        if (farmer.getUser() != null) {
            User user = farmer.getUser();
            if (dto.getFullName() != null) user.setFullName(dto.getFullName());
            if (dto.getMobile() != null) user.setMobile(dto.getMobile());
        }

        farmerRepository.save(farmer);
    }

    private FarmerProfileDto convert(Farmer farmer) {
        FarmerProfileDto dto = new FarmerProfileDto();
        dto.setId(farmer.getId());
        dto.setFarmName(farmer.getFarmName());
        dto.setFarmLocation(farmer.getFarmLocation());
        dto.setBankAccountNumber(farmer.getBankAccountNumber());
        dto.setIfscCode(farmer.getIfscCode());
        if (farmer.getUser() != null) {
            dto.setFullName(farmer.getUser().getFullName());
            dto.setEmail(farmer.getUser().getEmail());
            dto.setMobile(farmer.getUser().getMobile());
        }
        return dto;
    }
}
