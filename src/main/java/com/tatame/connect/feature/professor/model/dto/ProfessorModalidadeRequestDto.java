package com.tatame.connect.feature.professor.model.dto;

import com.tatame.connect.feature.modalidade.model.domain.ModalidadeEnum;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/** Uma modalidade que o professor ensina. Os campos pedidos dependem do grupo da modalidade. */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProfessorModalidadeRequestDto {

    @NotNull
    private ModalidadeEnum modalidade;

    /** Obrigatório só quando a modalidade é OUTRA. */
    @Size(max = 60)
    private String nomeOutra;

    /** Código do catálogo (GET /modalidades); texto livre na OUTRA; vazio quando não há graduação. */
    @Size(max = 60)
    private String graduacao;

    @NotNull
    @Min(0)
    @Max(80)
    private Integer tempoExperienciaAnos;

    @Size(max = 255)
    private String equipeLinhagem;

    @Min(0)
    private Integer cartelVitorias;

    @Min(0)
    private Integer cartelDerrotas;

    @Min(0)
    private Integer cartelEmpates;

    @Size(max = 500)
    private String titulos;
}
