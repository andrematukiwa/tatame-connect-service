package com.tatame.connect.feature.subscription.exception;

import com.tatame.connect.exception.base.BadRequestException;

public class InvalidPlanoCheckoutException extends BadRequestException {

    public InvalidPlanoCheckoutException() {
        super("Não é possível fazer checkout do plano GRATUITO");
    }
}
