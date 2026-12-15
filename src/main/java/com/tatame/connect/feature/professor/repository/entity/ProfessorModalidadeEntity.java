package com.tatame.connect.feature.professor.repository.entity;

import com.tatame.connect.feature.modalidade.model.domain.ModalidadeEnum;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "professor_modalidade", schema = "tatame")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProfessorModalidadeEntity {

    @Id
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "professor_id", nullable = false)
    private ProfessorProfileEntity professor;

    /** Posição no perfil: a 0 é a principal. */
    @Column(nullable = false)
    private Integer ordem;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private ModalidadeEnum modalidade;

    @Column(name = "nome_outra", length = 60)
    private String nomeOutra;

    @Column(length = 60)
    private String graduacao;

    @Column(name = "tempo_experiencia_anos", nullable = false)
    private Integer tempoExperienciaAnos;

    @Column(name = "equipe_linhagem")
    private String equipeLinhagem;

    @Column(name = "cartel_vitorias")
    private Integer cartelVitorias;

    @Column(name = "cartel_derrotas")
    private Integer cartelDerrotas;

    @Column(name = "cartel_empates")
    private Integer cartelEmpates;

    @Column(length = 500)
    private String titulos;

    @PrePersist
    protected void onCreate() {
        if (this.id == null) {
            this.id = UUID.randomUUID();
        }
    }
}
