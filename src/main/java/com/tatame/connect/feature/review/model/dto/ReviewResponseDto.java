package com.tatame.connect.feature.review.model.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record ReviewResponseDto(
    UUID id,
    UUID hiringId,
    Integer nota,
    String comentario,
    LocalDateTime criadoEm
) {
}
