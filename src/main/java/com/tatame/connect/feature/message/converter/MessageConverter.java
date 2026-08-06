package com.tatame.connect.feature.message.converter;

import com.tatame.connect.feature.message.model.dto.MessageResponseDto;
import com.tatame.connect.feature.message.repository.entity.MessageEntity;

public final class MessageConverter {

    private MessageConverter() {
    }

    public static MessageResponseDto toResponseDto(MessageEntity entity) {
        return new MessageResponseDto(
            entity.getId(),
            entity.getConversationId(),
            entity.getAutorId(),
            entity.getCorpo(),
            Boolean.TRUE.equals(entity.getLida()),
            entity.getCreatedAt()
        );
    }
}
