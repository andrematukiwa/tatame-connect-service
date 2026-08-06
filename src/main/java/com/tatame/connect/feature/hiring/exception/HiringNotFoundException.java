package com.tatame.connect.feature.hiring.exception;

import com.tatame.connect.exception.base.NotFoundException;
import java.util.UUID;

public class HiringNotFoundException extends NotFoundException {

    public HiringNotFoundException(UUID id) {
        super("Contratação não encontrada: " + id);
    }
}
