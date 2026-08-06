package com.tatame.connect.feature.message.converter;

import com.tatame.connect.feature.message.model.dto.ConversationResponseDto;
import com.tatame.connect.feature.message.repository.entity.ConversationEntity;

public final class ConversationConverter {

    private ConversationConverter() {
    }

    public static ConversationResponseDto toResponseDto(ConversationEntity entity) {
        return new ConversationResponseDto(
            entity.getId(),
            entity.getParticipanteAId(),
            entity.getParticipanteBId(),
            Boolean.TRUE.equals(entity.getArquivada()),
            entity.getCreatedAt()
        );
    }
}
