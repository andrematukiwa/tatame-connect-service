package com.tatame.connect.feature.hiring.service.impl;

import com.tatame.connect.exception.base.ForbiddenException;
import com.tatame.connect.feature.hiring.converter.HiringConverter;
import com.tatame.connect.feature.hiring.exception.HiringNotFoundException;
import com.tatame.connect.feature.hiring.model.dto.HiringRequestDto;
import com.tatame.connect.feature.hiring.model.dto.HiringResponseDto;
import com.tatame.connect.feature.hiring.repository.HiringRepository;
import com.tatame.connect.feature.hiring.repository.entity.HiringEntity;
import com.tatame.connect.feature.hiring.service.HiringService;
import com.tatame.connect.feature.vaga.exception.VagaNotFoundException;
import com.tatame.connect.feature.vaga.model.domain.StatusVagaEnum;
import com.tatame.connect.feature.vaga.repository.VagaRepository;
import com.tatame.connect.feature.vaga.repository.entity.VagaEntity;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class HiringServiceImpl implements HiringService {

    private final HiringRepository hiringRepository;
    private final VagaRepository vagaRepository;

    @Override
    @Transactional
    public HiringResponseDto create(UUID academiaId, HiringRequestDto request) {
        VagaEntity vaga = vagaRepository
            .findById(request.getVagaId())
            .orElseThrow(() -> new VagaNotFoundException(request.getVagaId()));

        if (!vaga.getAcademiaId().equals(academiaId)) {
            throw new ForbiddenException(
                "Você não tem permissão para contratar em nome de outra academia"
            );
        }

        HiringEntity hiring = HiringEntity
            .builder()
            .vagaId(vaga.getId())
            .professorId(request.getProfessorId())
            .build();

        hiringRepository.save(hiring);

        vaga.setStatus(StatusVagaEnum.FECHADA);
        vagaRepository.save(vaga);

        return HiringConverter.toResponseDto(hiring);
    }

    @Override
    @Transactional(readOnly = true)
    public HiringResponseDto getById(UUID id) {
        return HiringConverter.toResponseDto(
            hiringRepository.findById(id).orElseThrow(() -> new HiringNotFoundException(id))
        );
    }
}
