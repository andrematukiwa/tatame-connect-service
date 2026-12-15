package com.tatame.connect.feature.professor.model.dto;

import com.tatame.connect.feature.modalidade.model.domain.GrupoModalidadeEnum;
import com.tatame.connect.feature.modalidade.model.domain.ModalidadeEnum;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/** Modalidade do professor já com os nomes prontos para exibir. */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProfessorModalidadeResponseDto {

    private ModalidadeEnum modalidade;
    /** Nome para exibir: o do catálogo, ou o texto livre quando é OUTRA. */
    private String modalidadeNome;
    private GrupoModalidadeEnum grupo;
    private String graduacao;
    private String graduacaoNome;
    /** Cores da faixa/luva (vazio quando a graduação não é por cor). */
    private List<String> graduacaoCores;
    private Integer tempoExperienciaAnos;
    private String equipeLinhagem;
    private Integer cartelVitorias;
    private Integer cartelDerrotas;
    private Integer cartelEmpates;
    private String titulos;
}
