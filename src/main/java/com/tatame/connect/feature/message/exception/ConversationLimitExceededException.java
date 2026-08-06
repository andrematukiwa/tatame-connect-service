package com.tatame.connect.feature.message.exception;

import com.tatame.connect.exception.base.PaymentRequiredException;

/**
 * Gate de plano: usuários GRATUITO só podem iniciar 3 conversas/mês.
 * HTTP 402 com mensagem clara para a UI oferecer upgrade de plano.
 */
public class ConversationLimitExceededException extends PaymentRequiredException {

    public ConversationLimitExceededException() {
        super(
            "Você atingiu o limite de 3 conversas iniciadas neste mês no plano GRATUITO. "
                + "Faça upgrade para o plano premium para iniciar conversas ilimitadas."
        );
    }
}
