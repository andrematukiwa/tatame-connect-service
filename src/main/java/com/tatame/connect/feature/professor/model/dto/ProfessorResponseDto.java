package com.tatame.connect.feature.professor.model.dto;

import com.tatame.connect.feature.professor.model.domain.DiaSemanaEnum;
import com.tatame.connect.feature.professor.model.domain.EspecialidadeEnum;
import com.tatame.connect.feature.professor.model.domain.FaixaEnum;
import com.tatame.connect.feature.professor.model.domain.PeriodoEnum;
import com.tatame.connect.feature.professor.model.domain.TipoCobrancaEnum;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProfessorResponseDto {

    private UUID id;
    private String nomeCompleto;
    private String telefoneWhatsapp;
    private String cidade;
    private String bairro;
    private String fotoUrl;
    private String certificadoUrl;
    /** Modalidades em ordem; a primeira é a principal. */
    private List<ProfessorModalidadeResponseDto> modalidades;
    /** Compatibilidade com o site anterior: faixa de Jiu-Jítsu (nula se não ensina Jiu-Jítsu). */
    private FaixaEnum faixa;
    /** Compatibilidade: equipe da primeira modalidade que tem equipe. */
    private String equipeLinhagem;
    /** Compatibilidade: maior experiência entre as modalidades. */
    private Integer tempoExperienciaAnos;
    private BigDecimal valorPretendido;
    private TipoCobrancaEnum tipoCobranca;
    private String bio;
    private Set<EspecialidadeEnum> especialidades;
    private Set<DiaSemanaEnum> diasDisponiveis;
    private Set<PeriodoEnum> periodosDisponiveis;
    private LocalDateTime criadoEm;
}
