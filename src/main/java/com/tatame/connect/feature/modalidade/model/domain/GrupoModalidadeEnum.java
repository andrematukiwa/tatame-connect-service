package com.tatame.connect.feature.modalidade.model.domain;

/** Define quais campos a modalidade pede no perfil do professor. */
public enum GrupoModalidadeEnum {
    /** Graduação por cor de faixa (Karatê, Judô, Jiu-Jítsu...). */
    FAIXA,
    /** Kyu/Dan, cordas ou títulos (Aikido, Capoeira, Sumô...). */
    GRADUACAO,
    /** Sem graduação oficial: anos de experiência, cartel e títulos (Boxe, MMA...). */
    SEM_GRADUACAO,
    /** Válvula de escape para arte fora da lista: nome e graduação em texto livre. */
    OUTRA
}
