package com.tatame.connect.feature.vaga.converter;

import com.tatame.connect.feature.vaga.model.domain.StatusVagaEnum;
import com.tatame.connect.feature.vaga.model.domain.Vaga;
import com.tatame.connect.feature.vaga.model.dto.VagaRequestDto;
import com.tatame.connect.feature.vaga.model.dto.VagaResponseDto;
import com.tatame.connect.feature.vaga.repository.entity.VagaEntity;
import java.util.HashSet;
import java.util.UUID;

public final class VagaConverter {

    private VagaConverter() {
    }

    public static Vaga toDomain(VagaRequestDto dto) {
        return Vaga
            .builder()
            .faixaMinima(dto.getFaixaMinima())
            .especialidades(new HashSet<>(dto.getEspecialidades()))
            .experienciaMinima(dto.getExperienciaMinima())
            .valorOferecido(dto.getValorOferecido())
            .horarios(dto.getHorarios())
            .descricao(dto.getDescricao())
            .build();
    }

    public static VagaEntity toEntity(UUID academiaId, Vaga domain) {
        return VagaEntity
            .builder()
            .academiaId(academiaId)
            .faixaMinima(domain.getFaixaMinima())
            .especialidades(new HashSet<>(domain.getEspecialidades()))
            .experienciaMinima(domain.getExperienciaMinima())
            .valorOferecido(domain.getValorOferecido())
            .status(StatusVagaEnum.ABERTA)
            .horarios(domain.getHorarios())
            .descricao(domain.getDescricao())
            .build();
    }

    public static void updateEntity(VagaEntity entity, Vaga domain) {
        entity.setFaixaMinima(domain.getFaixaMinima());
        entity.getEspecialidades().clear();
        entity.getEspecialidades().addAll(domain.getEspecialidades());
        entity.setExperienciaMinima(domain.getExperienciaMinima());
        entity.setValorOferecido(domain.getValorOferecido());
        entity.setHorarios(domain.getHorarios());
        entity.setDescricao(domain.getDescricao());
    }

    public static VagaResponseDto toResponseDto(VagaEntity entity) {
        return new VagaResponseDto(
            entity.getId(),
            entity.getAcademiaId(),
            entity.getFaixaMinima(),
            entity.getEspecialidades(),
            entity.getExperienciaMinima(),
            entity.getValorOferecido(),
            entity.getStatus(),
            entity.getHorarios(),
            entity.getDescricao()
        );
    }
}
