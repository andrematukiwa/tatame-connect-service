package com.tatame.connect.feature.modalidade.model.domain;

import java.text.Normalizer;
import java.util.List;
import java.util.Locale;

/**
 * Um degrau da graduação de uma modalidade. A ordem na lista da modalidade é a ordem da graduação,
 * da mais baixa para a mais alta (usada no filtro "graduação mínima").
 *
 * @param codigo identificador estável, gravado no banco (ex.: "AZUL", "KYU_3", "CONTRAMESTRE")
 * @param nome   como aparece para o usuário
 * @param cores  cores da faixa/luva em hexadecimal (vazio quando não é por cor)
 */
public record Graduacao(String codigo, String nome, List<String> cores) {

    static Graduacao titulo(String nome) {
        return new Graduacao(codigoDe(nome), nome, List.of());
    }

    static Graduacao comCores(String codigo, String nome, String... cores) {
        return new Graduacao(codigo, nome, List.of(cores));
    }

    /** "Menkyo Kaiden" -> "MENKYO_KAIDEN"; "Jūryō" -> "JURYO". */
    static String codigoDe(String nome) {
        return Normalizer.normalize(nome, Normalizer.Form.NFD)
            .replaceAll("\\p{M}", "")
            .replaceAll("[^A-Za-z0-9]+", "_")
            .replaceAll("^_|_$", "")
            .toUpperCase(Locale.ROOT);
    }
}
