package com.tatame.connect.feature.review.exception;

import com.tatame.connect.exception.base.ConflictException;

public class ReviewAlreadyExistsException extends ConflictException {

    public ReviewAlreadyExistsException() {
        super("Esta contratação já possui uma avaliação");
    }
}
