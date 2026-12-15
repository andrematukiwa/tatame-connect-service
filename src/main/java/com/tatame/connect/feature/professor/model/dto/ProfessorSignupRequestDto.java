package com.tatame.connect.feature.professor.model.dto;

import com.tatame.connect.feature.professor.model.domain.DiaSemanaEnum;
import com.tatame.connect.feature.professor.model.domain.EspecialidadeEnum;
import com.tatame.connect.feature.professor.model.domain.FaixaEnum;
import com.tatame.connect.feature.professor.model.domain.PeriodoEnum;
import com.tatame.connect.feature.professor.model.domain.TipoCobrancaEnum;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.Valid;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.util.List;
import java.util.Set;
import lombok.Data;

@Data
public class ProfessorSignupRequestDto {

    @NotBlank
    @Email
    private String email;

    @NotBlank
    @Size(min = 8, message = "A senha deve ter no minimo 8 caracteres")
    private String senha;

    @NotBlank
    private String nomeCompleto;

    @NotBlank
    private String telefoneWhatsapp;

    @NotBlank
    private String cidade;

    @NotBlank
    private String bairro;

    /**
     * Modalidades que o professor ensina (a primeira é a principal). Quando vem vazia, vale o
     * formato antigo abaixo (faixa + experiência + equipe = Jiu-Jítsu), usado pelo site anterior.
     */
    @Valid
    @Size(max = 5, message = "Informe no maximo 5 modalidades")
    private List<ProfessorModalidadeRequestDto> modalidades;

    /** Formato antigo, só Jiu-Jítsu. Ignorado quando modalidades vem preenchida. */
    private FaixaEnum faixa;

    /** Formato antigo. Ignorado quando modalidades vem preenchida. */
    private String equipeLinhagem;

    /** Formato antigo. Ignorado quando modalidades vem preenchida. */
    @Min(0)
    private Integer tempoExperienciaAnos;

    @NotEmpty
    private Set<EspecialidadeEnum> especialidades;

    @NotEmpty
    private Set<DiaSemanaEnum> diasDisponiveis;

    @NotEmpty
    private Set<PeriodoEnum> periodosDisponiveis;

    @NotNull
    private TipoCobrancaEnum tipoCobranca;

    @NotNull
    @DecimalMin(value = "0.0", inclusive = false)
    private BigDecimal valorPretendido;

    @Size(max = 500)
    private String bio;

    @JsonIgnore
    @AssertTrue(message = "Informe ao menos uma modalidade")
    public boolean isModalidadeInformada() {
        return (modalidades != null && !modalidades.isEmpty()) || (faixa != null && tempoExperienciaAnos != null);
    }

    @AssertTrue(message = "E necessario aceitar os Termos de Uso e a Politica de Privacidade")
    private boolean aceiteTermos;
}
