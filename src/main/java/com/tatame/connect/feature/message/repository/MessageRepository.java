package com.tatame.connect.feature.message.repository;

import com.tatame.connect.feature.message.repository.entity.MessageEntity;
import java.util.UUID;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MessageRepository extends JpaRepository<MessageEntity, UUID> {

    /** Mais recentes primeiro: a página 0 sempre traz as últimas mensagens. */
    Page<MessageEntity> findByConversationIdOrderByCreatedAtDesc(
        UUID conversationId,
        Pageable pageable
    );
}
