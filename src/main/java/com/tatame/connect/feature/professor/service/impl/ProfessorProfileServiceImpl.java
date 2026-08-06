package com.tatame.connect.feature.professor.service.impl;

import com.tatame.connect.feature.professor.converter.ProfessorProfileConverter;
import com.tatame.connect.feature.professor.exception.ProfessorProfileAlreadyExistsException;
import com.tatame.connect.feature.professor.exception.ProfessorProfileNotFoundException;
import com.tatame.connect.feature.professor.exception.UserIsNotProfessorException;
import com.tatame.connect.feature.professor.model.domain.EspecialidadeEnum;
import com.tatame.connect.feature.professor.model.domain.FaixaEnum;
import com.tatame.connect.feature.professor.model.domain.ProfessorProfile;
import com.tatame.connect.feature.professor.model.dto.ProfessorProfileResponseDto;
import com.tatame.connect.feature.professor.repository.ProfessorProfileHistoryRepository;
import com.tatame.connect.feature.professor.repository.ProfessorProfileRepository;
import com.tatame.connect.feature.professor.repository.ProfessorProfileSpecifications;
import com.tatame.connect.feature.professor.repository.entity.ProfessorProfileEntity;
import com.tatame.connect.feature.professor.repository.entity.ProfessorProfileHistoryEntity;
import com.tatame.connect.feature.professor.service.ProfessorProfileService;
import com.tatame.connect.feature.user.model.domain.TipoUsuarioEnum;
import com.tatame.connect.feature.user.repository.UserRepository;
import com.tatame.connect.feature.user.repository.entity.UserEntity;
import java.math.BigDecimal;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ProfessorProfileServiceImpl implements ProfessorProfileService {

    private final ProfessorProfileRepository professorProfileRepository;
    private final ProfessorProfileHistoryRepository professorProfileHistoryRepository;
    private final UserRepository userRepository;

    @Override
    @Transactional
    public ProfessorProfileResponseDto create(UUID userId, ProfessorProfile domain) {
        validateProfessorUser(userId);

        if (professorProfileRepository.existsByUserId(userId)) {
            throw new ProfessorProfileAlreadyExistsException();
        }

        ProfessorProfileEntity entity = ProfessorProfileConverter.toEntity(userId, domain);
        professorProfileRepository.save(entity);

        return ProfessorProfileConverter.toResponseDto(entity);
    }

    @Override
    @Transactional
    public ProfessorProfileResponseDto update(UUID userId, ProfessorProfile domain) {
        ProfessorProfileEntity entity = professorProfileRepository
            .findByUserId(userId)
            .orElseThrow(ProfessorProfileNotFoundException::new);

        if (
            entity.getValorPretendido() == null
                ? domain.getValorPretendido() != null
                : !entity.getValorPretendido().equals(domain.getValorPretendido())
        ) {
            professorProfileHistoryRepository.save(
                ProfessorProfileHistoryEntity.from(entity)
            );
        }

        ProfessorProfileConverter.updateEntity(entity, domain);
        professorProfileRepository.save(entity);

        return ProfessorProfileConverter.toResponseDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public ProfessorProfileResponseDto getById(UUID id) {
        return ProfessorProfileConverter.toResponseDto(getEntityById(id));
    }

    @Override
    @Transactional(readOnly = true)
    public ProfessorProfileResponseDto getByUserId(UUID userId) {
        ProfessorProfileEntity entity = professorProfileRepository
            .findByUserId(userId)
            .orElseThrow(ProfessorProfileNotFoundException::new);

        return ProfessorProfileConverter.toResponseDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ProfessorProfileResponseDto> search(
        String cidade,
        FaixaEnum faixaMinima,
        EspecialidadeEnum especialidade,
        BigDecimal valorMin,
        BigDecimal valorMax,
        Pageable pageable
    ) {
        return professorProfileRepository
            .findAll(
                ProfessorProfileSpecifications.withFilters(
                    cidade,
                    faixaMinima,
                    especialidade,
                    valorMin,
                    valorMax
                ),
                pageable
            )
            .map(ProfessorProfileConverter::toResponseDto);
    }

    private ProfessorProfileEntity getEntityById(UUID id) {
        return professorProfileRepository
            .findById(id)
            .orElseThrow(() -> new ProfessorProfileNotFoundException(id));
    }

    private void validateProfessorUser(UUID userId) {
        UserEntity user = userRepository
            .findById(userId)
            .orElseThrow(() -> new ProfessorProfileNotFoundException());

        if (user.getTipo() != TipoUsuarioEnum.PROFESSOR) {
            throw new UserIsNotProfessorException();
        }
    }
}
