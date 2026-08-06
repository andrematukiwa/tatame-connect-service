package com.tatame.connect.feature.favorite.service;

import com.tatame.connect.feature.favorite.model.dto.FavoriteResponseDto;
import java.util.List;
import java.util.UUID;

public interface FavoriteService {

    FavoriteResponseDto add(UUID userId, UUID alvoId);

    void remove(UUID userId, UUID alvoId);

    List<FavoriteResponseDto> getMine(UUID userId);
}
