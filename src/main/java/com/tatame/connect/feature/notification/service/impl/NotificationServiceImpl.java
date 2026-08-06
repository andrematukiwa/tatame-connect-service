package com.tatame.connect.feature.notification.service.impl;

import com.tatame.connect.feature.notification.converter.NotificationConverter;
import com.tatame.connect.feature.notification.exception.NotificationNotFoundException;
import com.tatame.connect.feature.notification.model.domain.NotificationTipoEnum;
import com.tatame.connect.feature.notification.model.dto.NotificationResponseDto;
import com.tatame.connect.feature.notification.repository.NotificationRepository;
import com.tatame.connect.feature.notification.repository.entity.NotificationEntity;
import com.tatame.connect.feature.notification.service.NotificationService;
import com.tatame.connect.feature.professor.model.domain.EspecialidadeEnum;
import com.tatame.connect.feature.professor.model.domain.FaixaEnum;
import com.tatame.connect.feature.professor.repository.ProfessorProfileRepository;
import com.tatame.connect.feature.professor.repository.entity.ProfessorProfileEntity;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

@Service
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;
    private final ProfessorProfileRepository professorProfileRepository;

    @Override
    @Transactional
    public void notificarProfessoresCompativeis(
        UUID vagaId,
        String cidade,
        FaixaEnum faixaMinima,
        Set<EspecialidadeEnum> especialidades
    ) {
        if (!StringUtils.hasText(cidade) || especialidades == null || especialidades.isEmpty()) {
            return;
        }

        List<FaixaEnum> faixasElegiveis = Arrays
            .stream(FaixaEnum.values())
            .filter(faixa -> faixa.ordinal() >= faixaMinima.ordinal())
            .toList();

        List<ProfessorProfileEntity> compativeis = professorProfileRepository.findCompativeis(
            cidade,
            faixasElegiveis,
            especialidades.stream().toList()
        );

        for (ProfessorProfileEntity professor : compativeis) {
            NotificationEntity notification = NotificationEntity
                .builder()
                .userId(professor.getUserId())
                .tipo(NotificationTipoEnum.NOVA_VAGA_COMPATIVEL)
                .payload(vagaId.toString())
                .lida(false)
                .build();

            notificationRepository.save(notification);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public Page<NotificationResponseDto> getMine(UUID userId, Pageable pageable) {
        return notificationRepository
            .findByUserId(userId, pageable)
            .map(NotificationConverter::toResponseDto);
    }

    @Override
    @Transactional
    public NotificationResponseDto markAsRead(UUID userId, UUID notificationId) {
        NotificationEntity notification = notificationRepository
            .findById(notificationId)
            .filter(n -> n.getUserId().equals(userId))
            .orElseThrow(() -> new NotificationNotFoundException(notificationId));

        notification.setLida(true);
        notificationRepository.save(notification);

        return NotificationConverter.toResponseDto(notification);
    }
}
