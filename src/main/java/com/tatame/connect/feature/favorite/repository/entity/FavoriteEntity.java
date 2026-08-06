package com.tatame.connect.feature.favorite.repository.entity;

import com.tatame.connect.shared.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import java.util.UUID;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

/**
 * Relação N:N entre usuários (professor favorita academia, ou
 * vice-versa). `criadoEm` do escopo é atendido pelo `createdAt` de
 * {@link BaseEntity}.
 */
@Entity
@Table(
    name = "favorite",
    schema = "tatame",
    uniqueConstraints = @UniqueConstraint(columnNames = { "user_id", "alvo_id" })
)
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class FavoriteEntity extends BaseEntity {

    @Column(name = "user_id", nullable = false)
    private UUID userId;

    @Column(name = "alvo_id", nullable = false)
    private UUID alvoId;
}
