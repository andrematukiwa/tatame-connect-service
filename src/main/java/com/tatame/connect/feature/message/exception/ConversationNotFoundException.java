package com.tatame.connect.feature.message.exception;

import com.tatame.connect.exception.base.NotFoundException;
import java.util.UUID;

public class ConversationNotFoundException extends NotFoundException {

    public ConversationNotFoundException(UUID id) {
        super("Conversa não encontrada: " + id);
    }
}
