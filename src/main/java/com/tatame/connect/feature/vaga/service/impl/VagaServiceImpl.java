package com.tatame.connect.feature.vaga.service.impl;

import com.tatame.connect.feature.academia.exception.UserIsNotAcademiaException;
import com.tatame.connect.feature.academia.repository.AcademiaProfileRepository;
import com.tatame.connect.feature.academia.repository.entity.AcademiaProfileEntity;
import com.tatame.connect.exception.base.ForbiddenException;
import com.tatame.connect.feature.notification.service.NotificationService;
import com.tatame.connect.feature.professor.model.domain.EspecialidadeEnum;
import com.tatame.connect.feature.professor.model.domain.FaixaEnum;
import com.tatame.connect.feature.user.model.domain.TipoUsuarioEnum;
import com.tatame.connect.feature.user.repository.UserRepository;
import com.tatame.connect.feature.user.repository.entity.UserEntity;
import com.tatame.connect.feature.vaga.converter.VagaConverter;
import com.tatame.connect.feature.vaga.exception.VagaNotFoundException;
import com.tatame.connect.feature.vaga.model.domain.StatusVagaEnum;
import com.tatame.connect.feature.vaga.model.domain.Vaga;
import com.tatame.connect.feature.vaga.model.dto.VagaResponseDto;
import com.tatame.connect.feature.vaga.repository.VagaHistoryRepository;
import com.tatame.connect.feature.vaga.repository.VagaRepository;
import com.tatame.connect.feature.vaga.repository.VagaSpecifications;
import com.tatame.connect.feature.vaga.repository.entity.VagaEntity;
import com.tatame.connect.feature.vaga.repository.entity.VagaHistoryEntity;
import com.tatame.connect.feature.vaga.service.VagaService;
import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

@Service
@RequiredArgsConstructor
public class VagaServiceImpl implements VagaService {

    private final VagaRepository vagaRepository;
    private final VagaHistoryRepository vagaHistoryRepository;
    private final UserRepository userRepository;
    private final AcademiaProfileRepository academiaProfileRepository;
    private final NotificationService notificationService;

    @Override
    @Transactional
    public VagaResponseDto create(UUID academiaId, Vaga domain) {
        validateAcademiaUser(academiaId);

        VagaEntity entity = VagaConverter.toEntity(academiaId, domain);
        vagaRepository.save(entity);

        String cidade = academiaProfileRepository
            .findByUserId(academiaId)
            .map(AcademiaProfileEntity::getCidade)
            .orElse(null);

        notificationService.notificarProfessoresCompativeis(
            entity.getId(),
            cidade,
            entity.getFaixaMinima(),
            entity.getEspecialidades()
        );

        return VagaConverter.toResponseDto(entity);
    }

    @Override
    @Transactional
    public VagaResponseDto update(UUID academiaId, UUID vagaId, Vaga domain) {
        VagaEntity entity = getOwnedEntity(academiaId, vagaId);

        if (
            entity.getValorOferecido() == null
                ? domain.getValorOferecido() != null
                : !entity.getValorOferecido().equals(domain.getValorOferecido())
        ) {
            vagaHistoryRepository.save(VagaHistoryEntity.from(entity));
        }

        VagaConverter.updateEntity(entity, domain);
        vagaRepository.save(entity);

        return VagaConverter.toResponseDto(entity);
    }

    @Override
    @Transactional
    public VagaResponseDto updateStatus(UUID academiaId, UUID vagaId, StatusVagaEnum status) {
        VagaEntity entity = getOwnedEntity(academiaId, vagaId);
        entity.setStatus(status);
        vagaRepository.save(entity);

        return VagaConverter.toResponseDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public VagaResponseDto getById(UUID id) {
        return VagaConverter.toResponseDto(
            vagaRepository.findById(id).orElseThrow(() -> new VagaNotFoundException(id))
        );
    }

    @Override
    @Transactional(readOnly = true)
    public Page<VagaResponseDto> search(
        String cidade,
        FaixaEnum faixaMinima,
        EspecialidadeEnum especialidade,
        BigDecimal valorMin,
        BigDecimal valorMax,
        StatusVagaEnum status,
        Pageable pageable
    ) {
        List<UUID> academiaIdsNaCidade = null;

        if (StringUtils.hasText(cidade)) {
            academiaIdsNaCidade = academiaProfileRepository
                .findByCidadeIgnoreCase(cidade)
                .stream()
                .map(AcademiaProfileEntity::getUserId)
                .toList();

            if (academiaIdsNaCidade.isEmpty()) {
                return Page.empty(pageable);
            }
        }

        return vagaRepository
            .findAll(
                VagaSpecifications.withFilters(
                    academiaIdsNaCidade,
                    faixaMinima,
                    especialidade,
                    valorMin,
                    valorMax,
                    status
                ),
                pageable
            )
            .map(VagaConverter::toResponseDto);
    }

    private VagaEntity getOwnedEntity(UUID academiaId, UUID vagaId) {
        VagaEntity entity = vagaRepository
            .findById(vagaId)
            .orElseThrow(() -> new VagaNotFoundException(vagaId));

        if (!entity.getAcademiaId().equals(academiaId)) {
            throw new ForbiddenException("Você não tem permissão para alterar esta vaga");
        }

        return entity;
    }

    private void validateAcademiaUser(UUID userId) {
        UserEntity user = userRepository
            .findById(userId)
            .orElseThrow(() -> new ForbiddenException("Usuário não encontrado"));

        if (user.getTipo() != TipoUsuarioEnum.ACADEMIA) {
            throw new UserIsNotAcademiaException();
        }
    }
}
