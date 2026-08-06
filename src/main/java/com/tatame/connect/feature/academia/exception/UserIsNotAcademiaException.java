package com.tatame.connect.feature.academia.exception;

import com.tatame.connect.exception.base.ForbiddenException;

public class UserIsNotAcademiaException extends ForbiddenException {

    public UserIsNotAcademiaException() {
        super("Somente usuários do tipo ACADEMIA podem realizar esta ação");
    }
}
