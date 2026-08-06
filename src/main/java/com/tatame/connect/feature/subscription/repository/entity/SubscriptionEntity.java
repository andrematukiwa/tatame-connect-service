package com.tatame.connect.feature.subscription.repository.entity;

import com.tatame.connect.feature.subscription.model.domain.SubscriptionStatusEnum;
import com.tatame.connect.feature.user.model.domain.PlanoEnum;
import com.tatame.connect.shared.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.util.UUID;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "subscription", schema = "tatame")
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class SubscriptionEntity extends BaseEntity {

    @Column(name = "user_id", nullable = false, unique = true)
    private UUID userId;

    @Enumerated(EnumType.STRING)
    @Column(name = "plano", nullable = false, length = 20)
    private PlanoEnum plano;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private SubscriptionStatusEnum status;

    @Column(name = "proxima_cobranca")
    private LocalDate proximaCobranca;
}
