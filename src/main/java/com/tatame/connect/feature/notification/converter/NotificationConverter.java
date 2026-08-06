package com.tatame.connect.feature.notification.converter;

import com.tatame.connect.feature.notification.model.dto.NotificationResponseDto;
import com.tatame.connect.feature.notification.repository.entity.NotificationEntity;

public final class NotificationConverter {

    private NotificationConverter() {
    }

    public static NotificationResponseDto toResponseDto(NotificationEntity entity) {
        return new NotificationResponseDto(
            entity.getId(),
            entity.getTipo(),
            entity.getPayload(),
            Boolean.TRUE.equals(entity.getLida()),
            entity.getCreatedAt()
        );
    }
}
