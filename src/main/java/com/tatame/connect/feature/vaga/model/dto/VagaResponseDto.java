package com.tatame.connect.feature.vaga.model.dto;

import com.tatame.connect.feature.professor.model.domain.EspecialidadeEnum;
import com.tatame.connect.feature.professor.model.domain.FaixaEnum;
import com.tatame.connect.feature.vaga.model.domain.StatusVagaEnum;
import java.math.BigDecimal;
import java.util.Set;
import java.util.UUID;

public record VagaResponseDto(
    UUID id,
    UUID academiaId,
    FaixaEnum faixaMinima,
    Set<EspecialidadeEnum> especialidades,
    Integer experienciaMinima,
    BigDecimal valorOferecido,
    StatusVagaEnum status,
    String horarios,
    String descricao
) {
}
