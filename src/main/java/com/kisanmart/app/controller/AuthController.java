package com.kisanmart.app.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kisanmart.app.dto.LoginRequestDto;
import com.kisanmart.app.dto.LoginResponseDto;
import com.kisanmart.app.dto.UserDto;
import com.kisanmart.app.service.AuthService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@CrossOrigin("*")
public class AuthController {

	private final AuthService authService;

	@PostMapping("/register")
	public UserDto register(@RequestBody UserDto dto) {

		return authService.register(dto);
	}

	@PostMapping("/login")
	public LoginResponseDto login(@RequestBody LoginRequestDto dto) {

		return authService.login(dto);
	}
}
