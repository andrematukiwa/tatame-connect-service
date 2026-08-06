package com.tatame.connect.feature.professor.service;

import com.tatame.connect.feature.professor.model.domain.EspecialidadeEnum;
import com.tatame.connect.feature.professor.model.domain.FaixaEnum;
import com.tatame.connect.feature.professor.model.domain.ProfessorProfile;
import com.tatame.connect.feature.professor.model.dto.ProfessorProfileResponseDto;
import java.math.BigDecimal;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ProfessorProfileService {

    ProfessorProfileResponseDto create(UUID userId, ProfessorProfile domain);

    ProfessorProfileResponseDto update(UUID userId, ProfessorProfile domain);

    ProfessorProfileResponseDto getById(UUID id);

    ProfessorProfileResponseDto getByUserId(UUID userId);

    Page<ProfessorProfileResponseDto> search(
        String cidade,
        FaixaEnum faixaMinima,
        EspecialidadeEnum especialidade,
        BigDecimal valorMin,
        BigDecimal valorMax,
        Pageable pageable
    );
}
