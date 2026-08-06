package com.tatame.connect.feature.review.exception;

import com.tatame.connect.exception.base.NotFoundException;

/**
 * Lançada quando o {@code Hiring} referenciado não existe ou não
 * pertence à academia autenticada — nos dois casos devolvemos 404
 * (nunca revelamos a existência de um Hiring de outra academia).
 */
public class HiringNotFoundForReviewException extends NotFoundException {

    public HiringNotFoundForReviewException() {
        super("Contratação não encontrada para avaliação");
    }
}
