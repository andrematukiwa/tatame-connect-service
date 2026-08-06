package com.tatame.connect.feature.hiring.model.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record HiringResponseDto(
    UUID id,
    UUID vagaId,
    UUID professorId,
    LocalDateTime confirmadoEm
) {
}
