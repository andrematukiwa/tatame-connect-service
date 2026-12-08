package com.tatame.connect.feature.message.repository;

import com.tatame.connect.feature.message.repository.entity.ConversationEntity;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConversationRepository extends JpaRepository<ConversationEntity, UUID> {

    long countByParticipanteAIdAndCreatedAtBetween(
        UUID participanteAId,
        LocalDateTime start,
        LocalDateTime end
    );

    List<ConversationEntity> findByParticipanteAIdOrParticipanteBId(
        UUID participanteAId,
        UUID participanteBId
    );

    Optional<ConversationEntity> findFirstByParticipanteAIdAndParticipanteBIdOrderByCreatedAtAsc(
        UUID participanteAId,
        UUID participanteBId
    );

    Optional<ConversationEntity> findByParticipanteAIdAndParticipanteBId(
        UUID participanteAId,
        UUID participanteBId
    );
}
