package com.tatame.connect.feature.academia.converter;

import com.tatame.connect.feature.academia.model.domain.AcademiaProfile;
import com.tatame.connect.feature.academia.model.dto.AcademiaProfileRequestDto;
import com.tatame.connect.feature.academia.model.dto.AcademiaProfileResponseDto;
import com.tatame.connect.feature.academia.repository.entity.AcademiaProfileEntity;
import java.util.HashSet;
import java.util.UUID;

public final class AcademiaProfileConverter {

    private AcademiaProfileConverter() {
    }

    public static AcademiaProfile toDomain(AcademiaProfileRequestDto dto) {
        return AcademiaProfile
            .builder()
            .nome(dto.getNome())
            .responsavel(dto.getResponsavel())
            .tipoEspaco(dto.getTipoEspaco())
            .estrutura(
                dto.getEstrutura() == null ? new HashSet<>() : new HashSet<>(dto.getEstrutura())
            )
            .enderecoAproximado(dto.getEnderecoAproximado())
            .cidade(dto.getCidade())
            .bairro(dto.getBairro())
            .build();
    }

    public static AcademiaProfileEntity toEntity(UUID userId, AcademiaProfile domain) {
        return AcademiaProfileEntity
            .builder()
            .userId(userId)
            .nome(domain.getNome())
            .responsavel(domain.getResponsavel())
            .tipoEspaco(domain.getTipoEspaco())
            .estrutura(new HashSet<>(domain.getEstrutura()))
            .enderecoAproximado(domain.getEnderecoAproximado())
            .cidade(domain.getCidade())
            .bairro(domain.getBairro())
            .verificado(false)
            .build();
    }

    public static void updateEntity(AcademiaProfileEntity entity, AcademiaProfile domain) {
        entity.setNome(domain.getNome());
        entity.setResponsavel(domain.getResponsavel());
        entity.setTipoEspaco(domain.getTipoEspaco());
        entity.getEstrutura().clear();
        if (domain.getEstrutura() != null) {
            entity.getEstrutura().addAll(domain.getEstrutura());
        }
        entity.setEnderecoAproximado(domain.getEnderecoAproximado());
        entity.setCidade(domain.getCidade());
        entity.setBairro(domain.getBairro());
    }

    public static AcademiaProfileResponseDto toResponseDto(AcademiaProfileEntity entity) {
        return new AcademiaProfileResponseDto(
            entity.getId(),
            entity.getUserId(),
            entity.getNome(),
            entity.getResponsavel(),
            entity.getTipoEspaco(),
            entity.getEstrutura(),
            entity.getEnderecoAproximado(),
            entity.getCidade(),
            entity.getBairro(),
            Boolean.TRUE.equals(entity.getVerificado())
        );
    }
}
