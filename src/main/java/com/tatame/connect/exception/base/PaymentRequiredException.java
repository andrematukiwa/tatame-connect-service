package com.tatame.connect.exception.base;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

/**
 * HTTP 402 — usada para o gate de plano (ex.: limite de conversas/mês
 * de usuários no plano GRATUITO).
 */
public class PaymentRequiredException extends ResponseStatusException {

    public PaymentRequiredException(String message) {
        super(HttpStatus.PAYMENT_REQUIRED, message);
    }
}
