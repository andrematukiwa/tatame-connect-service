package com.tatame.connect.feature.professor.exception;

import com.tatame.connect.exception.base.ConflictException;

public class ProfessorProfileAlreadyExistsException extends ConflictException {

    public ProfessorProfileAlreadyExistsException() {
        super("Este usuário já possui um perfil de professor cadastrado");
    }
}
