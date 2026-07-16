package com.kisanmart.app.dto;

import com.kisanmart.app.enumClass.Role;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginResponseDto {

	private Long userId;
	private String fullName;
	private String email;
	private Role role;
}
