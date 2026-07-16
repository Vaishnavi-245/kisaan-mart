package com.kisanmart.app.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CustomerProfileDto {

    private Long id;
    private String fullName;
    private String email;
    private String mobile;
    private String address;
}
