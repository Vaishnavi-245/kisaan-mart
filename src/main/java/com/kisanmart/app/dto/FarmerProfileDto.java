package com.kisanmart.app.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FarmerProfileDto {

    private Long id;
    private String fullName;
    private String email;
    private String mobile;
    private String farmName;
    private String farmLocation;
    private String bankAccountNumber;
    private String ifscCode;
}
