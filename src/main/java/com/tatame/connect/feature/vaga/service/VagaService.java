package com.tatame.connect.feature.vaga.service;

import com.tatame.connect.feature.professor.model.domain.EspecialidadeEnum;
import com.tatame.connect.feature.professor.model.domain.FaixaEnum;
import com.tatame.connect.feature.vaga.model.domain.StatusVagaEnum;
import com.tatame.connect.feature.vaga.model.domain.Vaga;
import com.tatame.connect.feature.vaga.model.dto.VagaResponseDto;
import java.math.BigDecimal;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface VagaService {

    VagaResponseDto create(UUID academiaId, Vaga domain);

    VagaResponseDto update(UUID academiaId, UUID vagaId, Vaga domain);

    VagaResponseDto updateStatus(UUID academiaId, UUID vagaId, StatusVagaEnum status);

    VagaResponseDto getById(UUID id);

    Page<VagaResponseDto> search(
        String cidade,
        FaixaEnum faixaMinima,
        EspecialidadeEnum especialidade,
        BigDecimal valorMin,
        BigDecimal valorMax,
        StatusVagaEnum status,
        Pageable pageable
    );
}
