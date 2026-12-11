package com.tatame.connect.feature.academia.model.dto;

import com.tatame.connect.feature.academia.model.domain.TipoEspacoEnum;

public record AcademiaSearchFilter(
    String nome,
    String cidade,
    TipoEspacoEnum tipoEspaco
) {}
