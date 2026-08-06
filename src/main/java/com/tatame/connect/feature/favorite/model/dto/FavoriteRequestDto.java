package com.tatame.connect.feature.favorite.model.dto;

import jakarta.validation.constraints.NotNull;
import java.util.UUID;

public record FavoriteRequestDto(@NotNull UUID alvoId) {
}
