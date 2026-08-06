package com.tatame.connect.feature.subscription.exception;

import com.tatame.connect.exception.base.NotFoundException;

public class SubscriptionNotFoundException extends NotFoundException {

    public SubscriptionNotFoundException() {
        super("Assinatura não encontrada. Faça o checkout de um plano primeiro.");
    }
}
