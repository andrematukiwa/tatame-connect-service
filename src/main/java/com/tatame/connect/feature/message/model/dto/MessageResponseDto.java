package com.tatame.connect.feature.message.model.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record MessageResponseDto(
    UUID id,
    UUID conversationId,
    UUID autorId,
    String corpo,
    boolean lida,
    LocalDateTime enviadoEm
) {
}
