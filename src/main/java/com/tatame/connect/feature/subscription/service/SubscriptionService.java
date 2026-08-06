package com.tatame.connect.feature.subscription.service;

import com.tatame.connect.feature.subscription.model.dto.SubscriptionResponseDto;
import com.tatame.connect.feature.user.model.domain.PlanoEnum;
import java.util.UUID;

public interface SubscriptionService {

    SubscriptionResponseDto checkout(UUID userId, PlanoEnum plano);

    SubscriptionResponseDto getMine(UUID userId);
}
