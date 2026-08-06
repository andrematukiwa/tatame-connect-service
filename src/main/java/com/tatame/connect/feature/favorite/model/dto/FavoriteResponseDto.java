package com.tatame.connect.feature.favorite.model.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record FavoriteResponseDto(UUID id, UUID userId, UUID alvoId, LocalDateTime criadoEm) {
}
