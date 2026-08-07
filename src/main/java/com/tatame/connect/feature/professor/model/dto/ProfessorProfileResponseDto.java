package com.tatame.connect.feature.professor.model.dto;

import com.tatame.connect.feature.professor.model.domain.DisponibilidadeEnum;
import com.tatame.connect.feature.professor.model.domain.EspecialidadeEnum;
import com.tatame.connect.feature.professor.model.domain.FaixaEnum;
import java.math.BigDecimal;
import java.util.Set;
import java.util.UUID;

public record ProfessorProfileResponseDto(
    UUID id,
    UUID userId,
    String nome,
    FaixaEnum faixa,
    String equipe,
    Integer anosExperiencia,
    Set<EspecialidadeEnum> especialidades,
    Set<DisponibilidadeEnum> disponibilidade,
    BigDecimal valorPretendido,
    String bio,
    String cidade,
    String bairro
) {
}
