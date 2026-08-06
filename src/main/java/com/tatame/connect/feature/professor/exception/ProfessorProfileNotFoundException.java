package com.tatame.connect.feature.professor.exception;

import com.tatame.connect.exception.base.NotFoundException;
import java.util.UUID;

public class ProfessorProfileNotFoundException extends NotFoundException {

    public ProfessorProfileNotFoundException(UUID id) {
        super("Perfil de professor não encontrado: " + id);
    }

    public ProfessorProfileNotFoundException() {
        super("Perfil de professor não encontrado");
    }
}
