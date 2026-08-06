package com.tatame.connect.feature.academia.exception;

import com.tatame.connect.exception.base.ConflictException;

public class AcademiaProfileAlreadyExistsException extends ConflictException {

    public AcademiaProfileAlreadyExistsException() {
        super("Este usuário já possui um perfil de academia cadastrado");
    }
}
