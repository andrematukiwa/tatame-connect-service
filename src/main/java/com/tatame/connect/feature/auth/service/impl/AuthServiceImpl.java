package com.tatame.connect.feature.auth.service.impl;

import com.tatame.connect.feature.auth.exception.EmailAlreadyExistsException;
import com.tatame.connect.feature.auth.exception.InvalidCredentialsException;
import com.tatame.connect.feature.auth.model.dto.JwtResponseDto;
import com.tatame.connect.feature.auth.model.dto.LoginRequestDto;
import com.tatame.connect.feature.auth.model.dto.RegisterRequestDto;
import com.tatame.connect.feature.auth.service.AuthService;
import com.tatame.connect.feature.auth.service.JwtService;
import com.tatame.connect.feature.user.model.domain.PlanoEnum;
import com.tatame.connect.feature.user.repository.UserRepository;
import com.tatame.connect.feature.user.repository.entity.UserEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @Override
    @Transactional
    public JwtResponseDto register(RegisterRequestDto request) {
        String email = request.getEmail().trim().toLowerCase();

        if (userRepository.existsByEmail(email)) {
            throw new EmailAlreadyExistsException(email);
        }

        UserEntity user = UserEntity
            .builder()
            .email(email)
            .passwordHash(passwordEncoder.encode(request.getPassword()))
            .tipo(request.getTipo())
            .plano(PlanoEnum.GRATUITO)
            .build();

        userRepository.save(user);

        return toJwtResponse(user);
    }

    @Override
    @Transactional(readOnly = true)
    public JwtResponseDto login(LoginRequestDto request) {
        String email = request.getEmail().trim().toLowerCase();

        UserEntity user = userRepository
            .findByEmail(email)
            .orElseThrow(InvalidCredentialsException::new);

        if (!passwordEncoder.matches(request.getPassword(), user.getPasswordHash())) {
            throw new InvalidCredentialsException();
        }

        return toJwtResponse(user);
    }

    private JwtResponseDto toJwtResponse(UserEntity user) {
        return new JwtResponseDto(
            jwtService.generateToken(user),
            user.getId(),
            user.getTipo(),
            user.getPlano()
        );
    }
}
