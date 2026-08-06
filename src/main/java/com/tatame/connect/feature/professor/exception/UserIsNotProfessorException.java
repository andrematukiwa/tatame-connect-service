package com.tatame.connect.feature.professor.exception;

import com.tatame.connect.exception.base.ForbiddenException;

public class UserIsNotProfessorException extends ForbiddenException {

    public UserIsNotProfessorException() {
        super("Somente usuários do tipo PROFESSOR podem realizar esta ação");
    }
}
