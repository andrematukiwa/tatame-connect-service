package com.tatame.connect.feature.auth.exception;

import com.tatame.connect.exception.base.ConflictException;

public class EmailAlreadyExistsException extends ConflictException {

    public EmailAlreadyExistsException(String email) {
        super("Já existe uma conta cadastrada com o e-mail: " + email);
    }
}
