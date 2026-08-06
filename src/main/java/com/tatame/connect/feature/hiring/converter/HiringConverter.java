package com.tatame.connect.feature.hiring.converter;

import com.tatame.connect.feature.hiring.model.dto.HiringResponseDto;
import com.tatame.connect.feature.hiring.repository.entity.HiringEntity;

public final class HiringConverter {

    private HiringConverter() {
    }

    public static HiringResponseDto toResponseDto(HiringEntity entity) {
        return new HiringResponseDto(
            entity.getId(),
            entity.getVagaId(),
            entity.getProfessorId(),
            entity.getConfirmadoEm()
        );
    }
}
