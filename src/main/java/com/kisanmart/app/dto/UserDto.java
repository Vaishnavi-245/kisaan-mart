package com.kisanmart.app.dto;

import com.kisanmart.app.enumClass.Role;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDto {

	private Long id;

	private String fullName;

	private String email;

	private String password;

	private String mobile;

	private Role role;

	private Boolean active;

	private Boolean blocked;
}