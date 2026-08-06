package com.tatame.connect.feature.academia.service.impl;

import com.tatame.connect.feature.academia.converter.AcademiaProfileConverter;
import com.tatame.connect.feature.academia.exception.AcademiaProfileAlreadyExistsException;
import com.tatame.connect.feature.academia.exception.AcademiaProfileNotFoundException;
import com.tatame.connect.feature.academia.exception.UserIsNotAcademiaException;
import com.tatame.connect.feature.academia.model.domain.AcademiaProfile;
import com.tatame.connect.feature.academia.model.dto.AcademiaProfileResponseDto;
import com.tatame.connect.feature.academia.repository.AcademiaProfileRepository;
import com.tatame.connect.feature.academia.repository.entity.AcademiaProfileEntity;
import com.tatame.connect.feature.academia.service.AcademiaProfileService;
import com.tatame.connect.feature.user.model.domain.TipoUsuarioEnum;
import com.tatame.connect.feature.user.repository.UserRepository;
import com.tatame.connect.feature.user.repository.entity.UserEntity;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

@Service
@RequiredArgsConstructor
public class AcademiaProfileServiceImpl implements AcademiaProfileService {

    private final AcademiaProfileRepository academiaProfileRepository;
    private final UserRepository userRepository;

    @Override
    @Transactional
    public AcademiaProfileResponseDto create(UUID userId, AcademiaProfile domain) {
        validateAcademiaUser(userId);

        if (academiaProfileRepository.existsByUserId(userId)) {
            throw new AcademiaProfileAlreadyExistsException();
        }

        AcademiaProfileEntity entity = AcademiaProfileConverter.toEntity(userId, domain);
        academiaProfileRepository.save(entity);

        return AcademiaProfileConverter.toResponseDto(entity);
    }

    @Override
    @Transactional
    public AcademiaProfileResponseDto update(UUID userId, AcademiaProfile domain) {
        AcademiaProfileEntity entity = academiaProfileRepository
            .findByUserId(userId)
            .orElseThrow(AcademiaProfileNotFoundException::new);

        AcademiaProfileConverter.updateEntity(entity, domain);
        academiaProfileRepository.save(entity);

        return AcademiaProfileConverter.toResponseDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public AcademiaProfileResponseDto getById(UUID id) {
        return AcademiaProfileConverter.toResponseDto(
            academiaProfileRepository
                .findById(id)
                .orElseThrow(() -> new AcademiaProfileNotFoundException(id))
        );
    }

    @Override
    @Transactional(readOnly = true)
    public AcademiaProfileResponseDto getByUserId(UUID userId) {
        return AcademiaProfileConverter.toResponseDto(
            academiaProfileRepository
                .findByUserId(userId)
                .orElseThrow(AcademiaProfileNotFoundException::new)
        );
    }

    @Override
    @Transactional(readOnly = true)
    public Page<AcademiaProfileResponseDto> search(String cidade, Pageable pageable) {
        Page<AcademiaProfileEntity> page = StringUtils.hasText(cidade)
            ? academiaProfileRepository.findByCidadeIgnoreCase(cidade, pageable)
            : academiaProfileRepository.findAll(pageable);

        return page.map(AcademiaProfileConverter::toResponseDto);
    }

    private void validateAcademiaUser(UUID userId) {
        UserEntity user = userRepository
            .findById(userId)
            .orElseThrow(AcademiaProfileNotFoundException::new);

        if (user.getTipo() != TipoUsuarioEnum.ACADEMIA) {
            throw new UserIsNotAcademiaException();
        }
    }
}
