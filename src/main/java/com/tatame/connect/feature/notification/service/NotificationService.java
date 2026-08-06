package com.tatame.connect.feature.notification.service;

import com.tatame.connect.feature.notification.model.dto.NotificationResponseDto;
import com.tatame.connect.feature.professor.model.domain.EspecialidadeEnum;
import com.tatame.connect.feature.professor.model.domain.FaixaEnum;
import java.util.Set;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface NotificationService {

    /**
     * Regra de matching: professores da mesma cidade da vaga, com faixa
     * igual ou superior à faixa mínima exigida e com pelo menos uma
     * especialidade em comum recebem uma notificação NOVA_VAGA_COMPATIVEL.
     */
    void notificarProfessoresCompativeis(
        UUID vagaId,
        String cidade,
        FaixaEnum faixaMinima,
        Set<EspecialidadeEnum> especialidades
    );

    Page<NotificationResponseDto> getMine(UUID userId, Pageable pageable);

    NotificationResponseDto markAsRead(UUID userId, UUID notificationId);
}
