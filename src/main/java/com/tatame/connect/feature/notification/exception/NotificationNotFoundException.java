package com.tatame.connect.feature.notification.exception;

import com.tatame.connect.exception.base.NotFoundException;
import java.util.UUID;

public class NotificationNotFoundException extends NotFoundException {

    public NotificationNotFoundException(UUID id) {
        super("Notificação não encontrada: " + id);
    }
}
