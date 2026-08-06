package com.tatame.connect.feature.academia.exception;

import com.tatame.connect.exception.base.NotFoundException;
import java.util.UUID;

public class AcademiaProfileNotFoundException extends NotFoundException {

    public AcademiaProfileNotFoundException(UUID id) {
        super("Perfil de academia não encontrado: " + id);
    }

    public AcademiaProfileNotFoundException() {
        super("Perfil de academia não encontrado");
    }
}
