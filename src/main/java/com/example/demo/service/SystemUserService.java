package com.example.demo.service;

import com.example.demo.dto.AuthRequestDto;
import com.example.demo.dto.AuthResponseDto;
import com.example.demo.dto.RegisterDto;
import com.example.demo.entity.SystemUser;

public interface SystemUserService {
    AuthResponseDto register(RegisterDto dto);
    AuthResponseDto login(AuthRequestDto dto);
    SystemUser getById(Long id);
}
