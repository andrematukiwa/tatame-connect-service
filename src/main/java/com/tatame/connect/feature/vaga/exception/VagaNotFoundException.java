package com.tatame.connect.feature.vaga.exception;

import com.tatame.connect.exception.base.NotFoundException;
import java.util.UUID;

public class VagaNotFoundException extends NotFoundException {

    public VagaNotFoundException(UUID id) {
        super("Vaga não encontrada: " + id);
    }
}
