package com.tatame.connect.feature.notification.repository.entity;

import com.tatame.connect.feature.notification.model.domain.NotificationTipoEnum;
import com.tatame.connect.shared.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import java.util.UUID;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

/**
 * O payload é persistido como texto simples (sem hypersistence-utils /
 * jsonb neste projeto); guarda normalmente um id de referência (ex.: o
 * id da vaga) ou uma mensagem curta já formatada.
 */
@Entity
@Table(name = "notification", schema = "tatame")
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class NotificationEntity extends BaseEntity {

    @Column(name = "user_id", nullable = false)
    private UUID userId;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo", nullable = false, length = 30)
    private NotificationTipoEnum tipo;

    @Column(name = "payload", columnDefinition = "text")
    private String payload;

    @Column(name = "lida", nullable = false)
    private Boolean lida;

    @PrePersist
    private void onCreateDefaults() {
        if (this.lida == null) {
            this.lida = false;
        }
    }
}
