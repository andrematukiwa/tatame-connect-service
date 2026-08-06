package com.tatame.connect.feature.academia.model.domain;

import java.util.Set;
import java.util.UUID;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AcademiaProfile {

    private UUID id;
    private UUID userId;
    private String nome;
    private String responsavel;
    private TipoEspacoEnum tipoEspaco;
    private Set<EstruturaEnum> estrutura;
    private String enderecoAproximado;
    private String cidade;
    private String bairro;
}
