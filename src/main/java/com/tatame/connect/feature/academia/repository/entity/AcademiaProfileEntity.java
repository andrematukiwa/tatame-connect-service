package com.tatame.connect.feature.academia.repository.entity;

import com.tatame.connect.feature.academia.model.domain.EstruturaEnum;
import com.tatame.connect.feature.academia.model.domain.TipoEspacoEnum;
import com.tatame.connect.shared.BaseEntity;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "academia_profile", schema = "tatame")
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@EqualsAndHashCode(callSuper = false)
public class AcademiaProfileEntity extends BaseEntity {

    @Column(name = "user_id", nullable = false, unique = true)
    private UUID userId;

    @Column(name = "nome", nullable = false)
    private String nome;

    @Column(name = "responsavel")
    private String responsavel;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_espaco", nullable = false, length = 20)
    private TipoEspacoEnum tipoEspaco;

    @ElementCollection(targetClass = EstruturaEnum.class, fetch = jakarta.persistence.FetchType.EAGER)
    @CollectionTable(
        name = "academia_profile_estrutura",
        schema = "tatame",
        joinColumns = @JoinColumn(name = "academia_profile_id")
    )
    @Enumerated(EnumType.STRING)
    @Column(name = "estrutura", nullable = false, length = 30)
    @Builder.Default
    private Set<EstruturaEnum> estrutura = new HashSet<>();

    @Column(name = "endereco_aproximado")
    private String enderecoAproximado;

    @Column(name = "cidade", nullable = false)
    private String cidade;

    @Column(name = "bairro")
    private String bairro;

    @Column(name = "verificado", nullable = false)
    private Boolean verificado;

    @PrePersist
    private void onCreateDefaults() {
        if (this.verificado == null) {
            this.verificado = false;
        }
    }
}
