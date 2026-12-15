package com.tatame.connect.feature.modalidade.model.dto;

import com.tatame.connect.feature.modalidade.model.domain.Graduacao;
import com.tatame.connect.feature.modalidade.model.domain.GrupoModalidadeEnum;
import com.tatame.connect.feature.modalidade.model.domain.ModalidadeEnum;
import java.util.List;

/** Uma modalidade do catálogo, com as graduações em ordem crescente. */
public record ModalidadeResponseDto(
    ModalidadeEnum codigo,
    String nome,
    GrupoModalidadeEnum grupo,
    boolean destaque,
    boolean grappling,
    String observacao,
    List<Graduacao> graduacoes
) {
    public static ModalidadeResponseDto of(ModalidadeEnum modalidade) {
        return new ModalidadeResponseDto(
            modalidade,
            modalidade.getNome(),
            modalidade.getGrupo(),
            modalidade.isDestaque(),
            modalidade.isGrappling(),
            modalidade.getObservacao(),
            modalidade.getGraduacoes()
        );
    }
}
