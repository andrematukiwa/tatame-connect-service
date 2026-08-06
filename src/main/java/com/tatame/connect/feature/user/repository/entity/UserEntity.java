package com.tatame.connect.feature.user.repository.entity;

import com.tatame.connect.feature.user.model.domain.PlanoEnum;
import com.tatame.connect.feature.user.model.domain.TipoUsuarioEnum;
import com.tatame.connect.shared.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

/**
 * O campo `criadoEm` pedido no escopo é atendido pelo `createdAt` de
 * {@link BaseEntity}, evitando duplicidade de colunas de auditoria.
 */
@Entity
@Table(name = "users", schema = "tatame")
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class UserEntity extends BaseEntity {

    @Column(name = "email", nullable = false, unique = true)
    private String email;

    @Column(name = "password_hash", nullable = false)
    private String passwordHash;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo", nullable = false, length = 20, updatable = false)
    private TipoUsuarioEnum tipo;

    @Enumerated(EnumType.STRING)
    @Column(name = "plano", nullable = false, length = 20)
    private PlanoEnum plano;

    @PrePersist
    private void onCreateDefaults() {
        if (this.plano == null) {
            this.plano = PlanoEnum.GRATUITO;
        }
    }
}
