package com.kisanmart.app.service;

import com.kisanmart.app.dto.LoginRequestDto;
import com.kisanmart.app.dto.LoginResponseDto;
import com.kisanmart.app.dto.UserDto;

public interface AuthService {

	UserDto register(UserDto dto);

	LoginResponseDto login(LoginRequestDto dto);
}
