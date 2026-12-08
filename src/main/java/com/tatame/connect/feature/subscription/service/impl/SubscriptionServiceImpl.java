package com.tatame.connect.feature.subscription.service.impl;

import com.tatame.connect.exception.base.BadRequestException;
import com.tatame.connect.exception.base.NotFoundException;
import com.tatame.connect.feature.subscription.converter.SubscriptionConverter;
import com.tatame.connect.feature.subscription.exception.InvalidPlanoCheckoutException;
import com.tatame.connect.feature.subscription.exception.SubscriptionNotFoundException;
import com.tatame.connect.feature.subscription.model.domain.SubscriptionStatusEnum;
import com.tatame.connect.feature.subscription.model.dto.SubscriptionResponseDto;
import com.tatame.connect.feature.subscription.repository.SubscriptionRepository;
import com.tatame.connect.feature.subscription.repository.entity.SubscriptionEntity;
import com.tatame.connect.feature.subscription.service.SubscriptionService;
import com.tatame.connect.feature.user.model.domain.PlanoEnum;
import com.tatame.connect.feature.user.model.domain.TipoUsuarioEnum;
import com.tatame.connect.feature.user.repository.UserRepository;
import com.tatame.connect.feature.user.repository.entity.UserEntity;
import java.time.LocalDate;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Checkout mockado: ativa a assinatura na hora, sem integração com
 * gateway de pagamento real.
 */
@Service
@RequiredArgsConstructor
public class SubscriptionServiceImpl implements SubscriptionService {

    private final SubscriptionRepository subscriptionRepository;
    private final UserRepository userRepository;

    @Override
    @Transactional
    public SubscriptionResponseDto checkout(UUID userId, PlanoEnum plano) {
        if (PlanoEnum.GRATUITO.equals(plano)) {
            throw new InvalidPlanoCheckoutException();
        }

        UserEntity user = userRepository
            .findById(userId)
            .orElseThrow(() -> new NotFoundException("Usuário não encontrado"));

        TipoUsuarioEnum tipoDoPlano = PlanoEnum.PREMIUM_ACADEMIA.equals(plano)
            ? TipoUsuarioEnum.ACADEMIA
            : TipoUsuarioEnum.PROFESSOR;

        if (user.getTipo() != tipoDoPlano) {
            throw new BadRequestException(
                "O plano " + plano + " não está disponível para contas do tipo " + user.getTipo()
            );
        }

        SubscriptionEntity subscription = subscriptionRepository
            .findByUserId(userId)
            .orElseGet(() -> SubscriptionEntity.builder().userId(userId).build());

        subscription.setPlano(plano);
        subscription.setStatus(SubscriptionStatusEnum.ACTIVE);
        subscription.setProximaCobranca(LocalDate.now().plusMonths(1));
        subscriptionRepository.save(subscription);

        user.setPlano(plano);
        userRepository.save(user);

        return SubscriptionConverter.toResponseDto(subscription);
    }

    @Override
    @Transactional(readOnly = true)
    public SubscriptionResponseDto getMine(UUID userId) {
        return SubscriptionConverter.toResponseDto(
            subscriptionRepository
                .findByUserId(userId)
                .orElseThrow(SubscriptionNotFoundException::new)
        );
    }
}
