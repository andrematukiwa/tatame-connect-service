package com.tatame.connect.feature.subscription.converter;

import com.tatame.connect.feature.subscription.model.dto.SubscriptionResponseDto;
import com.tatame.connect.feature.subscription.repository.entity.SubscriptionEntity;

public final class SubscriptionConverter {

    private SubscriptionConverter() {
    }

    public static SubscriptionResponseDto toResponseDto(SubscriptionEntity entity) {
        return new SubscriptionResponseDto(
            entity.getId(),
            entity.getUserId(),
            entity.getPlano(),
            entity.getStatus(),
            entity.getProximaCobranca()
        );
    }
}
