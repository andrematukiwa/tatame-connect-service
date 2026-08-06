package com.tatame.connect.feature.favorite.converter;

import com.tatame.connect.feature.favorite.model.dto.FavoriteResponseDto;
import com.tatame.connect.feature.favorite.repository.entity.FavoriteEntity;

public final class FavoriteConverter {

    private FavoriteConverter() {
    }

    public static FavoriteResponseDto toResponseDto(FavoriteEntity entity) {
        return new FavoriteResponseDto(
            entity.getId(),
            entity.getUserId(),
            entity.getAlvoId(),
            entity.getCreatedAt()
        );
    }
}
