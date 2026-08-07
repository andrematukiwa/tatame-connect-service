package com.tatame.connect.feature.professor.converter;

import com.tatame.connect.feature.professor.model.dto.ProfessorProfileRequestDto;
import com.tatame.connect.feature.professor.model.dto.ProfessorProfileResponseDto;
import com.tatame.connect.feature.professor.model.domain.ProfessorProfile;
import com.tatame.connect.feature.professor.repository.entity.ProfessorProfileEntity;
import java.util.HashSet;
import java.util.UUID;

public final class ProfessorProfileConverter {

    private ProfessorProfileConverter() {
    }

    public static ProfessorProfile toDomain(ProfessorProfileRequestDto dto) {
        return ProfessorProfile
            .builder()
            .nome(dto.getNome())
            .faixa(dto.getFaixa())
            .equipe(dto.getEquipe())
            .anosExperiencia(dto.getAnosExperiencia())
            .especialidades(new HashSet<>(dto.getEspecialidades()))
            .disponibilidade(
                dto.getDisponibilidade() == null
                    ? new HashSet<>()
                    : new HashSet<>(dto.getDisponibilidade())
            )
            .valorPretendido(dto.getValorPretendido())
            .bio(dto.getBio())
            .cidade(dto.getCidade())
            .bairro(dto.getBairro())
            .build();
    }

    public static ProfessorProfileEntity toEntity(UUID userId, ProfessorProfile domain) {
        return ProfessorProfileEntity
            .builder()
            .userId(userId)
            .nome(domain.getNome())
            .faixa(domain.getFaixa())
            .equipe(domain.getEquipe())
            .anosExperiencia(domain.getAnosExperiencia())
            .especialidades(new HashSet<>(domain.getEspecialidades()))
            .disponibilidade(new HashSet<>(domain.getDisponibilidade()))
            .valorPretendido(domain.getValorPretendido())
            .bio(domain.getBio())
            .cidade(domain.getCidade())
            .bairro(domain.getBairro())
            .build();
    }

    public static void updateEntity(ProfessorProfileEntity entity, ProfessorProfile domain) {
        entity.setNome(domain.getNome());
        entity.setFaixa(domain.getFaixa());
        entity.setEquipe(domain.getEquipe());
        entity.setAnosExperiencia(domain.getAnosExperiencia());
        entity.getEspecialidades().clear();
        entity.getEspecialidades().addAll(domain.getEspecialidades());
        entity.getDisponibilidade().clear();
        if (domain.getDisponibilidade() != null) {
            entity.getDisponibilidade().addAll(domain.getDisponibilidade());
        }
        entity.setValorPretendido(domain.getValorPretendido());
        entity.setBio(domain.getBio());
        entity.setCidade(domain.getCidade());
        entity.setBairro(domain.getBairro());
    }

    public static ProfessorProfileResponseDto toResponseDto(ProfessorProfileEntity entity) {
        return new ProfessorProfileResponseDto(
            entity.getId(),
            entity.getUserId(),
            entity.getNome(),
            entity.getFaixa(),
            entity.getEquipe(),
            entity.getAnosExperiencia(),
            entity.getEspecialidades(),
            entity.getDisponibilidade(),
            entity.getValorPretendido(),
            entity.getBio(),
            entity.getCidade(),
            entity.getBairro()
        );
    }
}
