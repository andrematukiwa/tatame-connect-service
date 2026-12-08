package com.tatame.connect.feature.message.service.impl;

import com.tatame.connect.exception.base.BadRequestException;
import com.tatame.connect.exception.base.ForbiddenException;
import com.tatame.connect.exception.base.NotFoundException;
import com.tatame.connect.feature.message.converter.ConversationConverter;
import com.tatame.connect.feature.message.converter.MessageConverter;
import com.tatame.connect.feature.message.exception.ConversationLimitExceededException;
import com.tatame.connect.feature.message.exception.ConversationNotFoundException;
import com.tatame.connect.feature.message.model.dto.ConversationResponseDto;
import com.tatame.connect.feature.message.model.dto.MessageResponseDto;
import com.tatame.connect.feature.message.repository.ConversationRepository;
import com.tatame.connect.feature.message.repository.MessageRepository;
import com.tatame.connect.feature.message.repository.entity.ConversationEntity;
import com.tatame.connect.feature.message.repository.entity.MessageEntity;
import com.tatame.connect.feature.message.service.ConversationService;
import com.tatame.connect.feature.user.model.domain.PlanoEnum;
import com.tatame.connect.feature.user.repository.UserRepository;
import com.tatame.connect.feature.user.repository.entity.UserEntity;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ConversationServiceImpl implements ConversationService {

    private static final int LIMITE_CONVERSAS_MES_GRATUITO = 3;

    private final ConversationRepository conversationRepository;
    private final MessageRepository messageRepository;
    private final UserRepository userRepository;

    @Override
    @Transactional
    public ConversationResponseDto start(UUID currentUserId, UUID participanteBId) {
        UserEntity autor = userRepository
            .findById(currentUserId)
            .orElseThrow(() -> new ForbiddenException("Usuário não encontrado"));

        if (currentUserId.equals(participanteBId)) {
            throw new BadRequestException("Não é possível iniciar uma conversa consigo mesmo");
        }

        if (!userRepository.existsById(participanteBId)) {
            throw new NotFoundException("Usuário não encontrado: " + participanteBId);
        }

        // Reaproveita a conversa já existente entre os dois (em qualquer direção),
        // para não duplicar a thread nem consumir a cota do plano GRATUITO.
        var existente = conversationRepository
            .findFirstByParticipanteAIdAndParticipanteBIdOrderByCreatedAtAsc(currentUserId, participanteBId)
            .or(() -> conversationRepository.findFirstByParticipanteAIdAndParticipanteBIdOrderByCreatedAtAsc(
                participanteBId,
                currentUserId
            ));

        if (existente.isPresent()) {
            return ConversationConverter.toResponseDto(existente.get());
        }

        if (PlanoEnum.GRATUITO.equals(autor.getPlano())) {
            LocalDateTime inicioDoMes = LocalDate
                .now()
                .withDayOfMonth(1)
                .atStartOfDay();
            LocalDateTime inicioProximoMes = inicioDoMes.plusMonths(1);

            long conversasNoMes = conversationRepository.countByParticipanteAIdAndCreatedAtBetween(
                currentUserId,
                inicioDoMes,
                inicioProximoMes
            );

            if (conversasNoMes >= LIMITE_CONVERSAS_MES_GRATUITO) {
                throw new ConversationLimitExceededException();
            }
        }

        ConversationEntity conversation = ConversationEntity
            .builder()
            .participanteAId(currentUserId)
            .participanteBId(participanteBId)
            .arquivada(false)
            .build();

        conversationRepository.save(conversation);

        return ConversationConverter.toResponseDto(conversation);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ConversationResponseDto> getMine(UUID currentUserId) {
        return conversationRepository
            .findByParticipanteAIdOrParticipanteBId(currentUserId, currentUserId)
            .stream()
            .map(ConversationConverter::toResponseDto)
            .toList();
    }

    @Override
    @Transactional
    public MessageResponseDto sendMessage(UUID currentUserId, UUID conversationId, String corpo) {
        ConversationEntity conversation = getOwnedConversation(currentUserId, conversationId);

        MessageEntity message = MessageEntity
            .builder()
            .conversationId(conversation.getId())
            .autorId(currentUserId)
            .corpo(corpo)
            .lida(false)
            .build();

        messageRepository.save(message);

        return MessageConverter.toResponseDto(message);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<MessageResponseDto> getMessages(
        UUID currentUserId,
        UUID conversationId,
        Pageable pageable
    ) {
        getOwnedConversation(currentUserId, conversationId);

        return messageRepository
            .findByConversationIdOrderByCreatedAtDesc(conversationId, pageable)
            .map(MessageConverter::toResponseDto);
    }

    private ConversationEntity getOwnedConversation(UUID currentUserId, UUID conversationId) {
        ConversationEntity conversation = conversationRepository
            .findById(conversationId)
            .orElseThrow(() -> new ConversationNotFoundException(conversationId));

        boolean participante =
            conversation.getParticipanteAId().equals(currentUserId)
                || conversation.getParticipanteBId().equals(currentUserId);

        if (!participante) {
            throw new ForbiddenException("Você não participa desta conversa");
        }

        return conversation;
    }
}
