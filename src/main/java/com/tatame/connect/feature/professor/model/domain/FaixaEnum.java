package com.tatame.connect.feature.professor.model.domain;

/**
 * Faixas de jiu-jitsu em ordem crescente de graduação. A ordinal é usada
 * apenas para comparação em memória (matching de vagas); a persistência
 * é sempre feita via nome (EnumType.STRING).
 */
public enum FaixaEnum {
    BRANCA,
    AZUL,
    ROXA,
    MARROM,
    PRETA,
    CORAL,
}
