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
 * `enviadoEm` do escopo é atendido pelo `createdAt` de {@link BaseEntity}.
 */
@Entity
@Table(name = "message", schema = "tatame")
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class MessageEntity extends BaseEntity {

    @Column(name = "conversation_id", nullable = false)
    private UUID conversationId;

    @Column(name = "autor_id", nullable = false)
    private UUID autorId;

    @Column(name = "corpo", nullable = false, columnDefinition = "text")
    private String corpo;

    @Column(name = "lida", nullable = false)
    private Boolean lida;

    @PrePersist
    private void onCreateDefaults() {
        if (this.lida == null) {
            this.lida = false;
        }
    }
}
