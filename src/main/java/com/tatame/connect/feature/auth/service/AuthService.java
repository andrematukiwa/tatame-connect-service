package com.tatame.connect.feature.auth.service;

import com.tatame.connect.feature.auth.model.dto.JwtResponseDto;
import com.tatame.connect.feature.auth.model.dto.LoginRequestDto;
import com.tatame.connect.feature.auth.model.dto.RegisterRequestDto;

public interface AuthService {
    JwtResponseDto register(RegisterRequestDto request);

    JwtResponseDto login(LoginRequestDto request);
}
