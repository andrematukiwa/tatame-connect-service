package com.tatame.connect.feature.message.repository.entity;

import com.tatame.connect.shared.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import java.util.UUID;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

/**
 * `participanteAId` é sempre quem iniciou a conversa — usado para o
 * gate de plano (3 conversas iniciadas/mês no plano GRATUITO). O campo
 * `criadaEm` do escopo é atendido pelo `createdAt` de {@link BaseEntity}.
 */
@Entity
@Table(name = "conversation", schema = "tatame")
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class ConversationEntity extends BaseEntity {

    @Column(name = "participante_a_id", nullable = false)
    private UUID participanteAId;

    @Column(name = "participante_b_id", nullable = false)
    private UUID participanteBId;

    @Column(name = "arquivada", nullable = false)
    private Boolean arquivada;

    @PrePersist
    private void onCreateDefaults() {
        if (this.arquivada == null) {
            this.arquivada = false;
        }
    }
}
