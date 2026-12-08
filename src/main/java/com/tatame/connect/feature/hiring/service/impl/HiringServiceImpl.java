package com.tatame.connect.feature.hiring.service.impl;

import com.tatame.connect.exception.base.BadRequestException;
import com.tatame.connect.exception.base.ConflictException;
import com.tatame.connect.exception.base.ForbiddenException;
import com.tatame.connect.exception.base.UnprocessableEntityException;
import com.tatame.connect.feature.hiring.converter.HiringConverter;
import com.tatame.connect.feature.hiring.exception.HiringNotFoundException;
import com.tatame.connect.feature.hiring.model.dto.HiringRequestDto;
import com.tatame.connect.feature.hiring.model.dto.HiringResponseDto;
import com.tatame.connect.feature.hiring.repository.HiringRepository;
import com.tatame.connect.feature.hiring.repository.entity.HiringEntity;
import com.tatame.connect.feature.hiring.service.HiringService;
import com.tatame.connect.feature.user.model.domain.TipoUsuarioEnum;
import com.tatame.connect.feature.user.repository.UserRepository;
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
    private final UserRepository userRepository;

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

        if (vaga.getStatus() != StatusVagaEnum.ABERTA) {
            throw new UnprocessableEntityException("A vaga não está aberta para contratação");
        }

        if (hiringRepository.existsByVagaId(vaga.getId())) {
            throw new ConflictException("Esta vaga já possui uma contratação");
        }

        boolean professorValido = userRepository
            .findById(request.getProfessorId())
            .map(user -> user.getTipo() == TipoUsuarioEnum.PROFESSOR)
            .orElse(false);

        if (!professorValido) {
            throw new BadRequestException("Professor inválido: " + request.getProfessorId());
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
    public HiringResponseDto getById(UUID currentUserId, UUID id) {
        HiringEntity hiring = hiringRepository
            .findById(id)
            .orElseThrow(() -> new HiringNotFoundException(id));

        boolean envolvido = hiring.getProfessorId().equals(currentUserId)
            || vagaRepository
                .findById(hiring.getVagaId())
                .map(vaga -> vaga.getAcademiaId().equals(currentUserId))
                .orElse(false);

        if (!envolvido) {
            // Não revelamos que a contratação existe para quem não participa dela.
            throw new HiringNotFoundException(id);
        }

        return HiringConverter.toResponseDto(hiring);
    }
}
