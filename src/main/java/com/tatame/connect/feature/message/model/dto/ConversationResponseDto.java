package com.tatame.connect.feature.message.model.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record ConversationResponseDto(
    UUID id,
    UUID participanteAId,
    UUID participanteBId,
    boolean arquivada,
    LocalDateTime criadaEm
) {
}
