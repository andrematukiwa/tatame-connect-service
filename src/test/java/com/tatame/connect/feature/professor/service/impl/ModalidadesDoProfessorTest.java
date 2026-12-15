package com.tatame.connect.feature.professor.service.impl;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.tatame.connect.exception.base.BadRequestException;
import com.tatame.connect.feature.modalidade.model.domain.ModalidadeEnum;
import com.tatame.connect.feature.professor.model.domain.EspecialidadeEnum;
import com.tatame.connect.feature.professor.model.domain.FaixaEnum;
import com.tatame.connect.feature.professor.model.dto.ProfessorModalidadeRequestDto;
import com.tatame.connect.feature.professor.repository.entity.ProfessorModalidadeEntity;
import com.tatame.connect.feature.professor.repository.entity.ProfessorProfileEntity;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.Test;

class ModalidadesDoProfessorTest {

    private static ProfessorModalidadeRequestDto m(ModalidadeEnum modalidade, String graduacao, int anos) {
        return ProfessorModalidadeRequestDto.builder()
            .modalidade(modalidade).graduacao(graduacao).tempoExperienciaAnos(anos).build();
    }

    @Test
    void semListaUsaAFaixaAntigaComoJiuJitsu() {
        var resultado = ModalidadesDoProfessor.resolver(null, FaixaEnum.CORAL, 20, " Alliance ");

        assertThat(resultado).singleElement().satisfies(r -> {
            assertThat(r.getModalidade()).isEqualTo(ModalidadeEnum.JIU_JITSU);
            assertThat(r.getGraduacao()).isEqualTo("VERMELHA_E_PRETA");
            assertThat(r.getTempoExperienciaAnos()).isEqualTo(20);
            assertThat(r.getEquipeLinhagem()).isEqualTo("Alliance");
        });
    }

    @Test
    void semListaESemFaixaRecusa() {
        assertThatThrownBy(() -> ModalidadesDoProfessor.resolver(List.of(), null, null, null))
            .isInstanceOf(BadRequestException.class)
            .hasMessageContaining("ao menos uma modalidade");
    }

    @Test
    void aceitaModalidadesDeGruposDiferentes() {
        var resultado = ModalidadesDoProfessor.resolver(List.of(
            m(ModalidadeEnum.JUDO, "ROXA", 6),
            m(ModalidadeEnum.AIKIDO, "DAN_2", 10),
            m(ModalidadeEnum.BOXE, "  ", 3),
            ProfessorModalidadeRequestDto.builder().modalidade(ModalidadeEnum.OUTRA)
                .nomeOutra(" Jeet Kune Do ").graduacao("Instrutor").tempoExperienciaAnos(4).build()
        ), null, null, null);

        assertThat(resultado).hasSize(4);
        assertThat(resultado.get(2).getGraduacao()).isNull();
        assertThat(resultado.get(3).getNomeOutra()).isEqualTo("Jeet Kune Do");
    }

    @Test
    void recusaGraduacaoQueNaoEDaModalidade() {
        assertThatThrownBy(() -> ModalidadesDoProfessor.resolver(List.of(m(ModalidadeEnum.KARATE, "CORAL", 5)), null, null, null))
            .isInstanceOf(BadRequestException.class)
            .hasMessageContaining("Graduacao invalida para Karatê");
    }

    @Test
    void exigeGraduacaoQuandoAModalidadeTemFaixas() {
        assertThatThrownBy(() -> ModalidadesDoProfessor.resolver(List.of(m(ModalidadeEnum.JUDO, null, 5)), null, null, null))
            .isInstanceOf(BadRequestException.class)
            .hasMessageContaining("Informe a graduacao em Judô");
    }

    @Test
    void recusaGraduacaoEmModalidadeSemFaixas() {
        assertThatThrownBy(() -> ModalidadesDoProfessor.resolver(List.of(m(ModalidadeEnum.MMA, "PRETA", 5)), null, null, null))
            .isInstanceOf(BadRequestException.class)
            .hasMessageContaining("MMA nao tem graduacao");
    }

    @Test
    void outraPrecisaDeNome() {
        assertThatThrownBy(() -> ModalidadesDoProfessor.resolver(List.of(m(ModalidadeEnum.OUTRA, null, 1)), null, null, null))
            .isInstanceOf(BadRequestException.class)
            .hasMessageContaining("nome da modalidade");
    }

    @Test
    void recusaModalidadeRepetida() {
        assertThatThrownBy(() -> ModalidadesDoProfessor.resolver(
            List.of(m(ModalidadeEnum.JUDO, "ROXA", 5), m(ModalidadeEnum.JUDO, "PRETA", 9)), null, null, null))
            .isInstanceOf(BadRequestException.class)
            .hasMessageContaining("Judô foi informada mais de uma vez");
    }

    @Test
    void noGiSoComLutaAgarrada() {
        var soKarate = List.of(m(ModalidadeEnum.KARATE, "PRETA", 5));
        assertThatThrownBy(() -> ModalidadesDoProfessor.validarEspecialidades(soKarate, Set.of(EspecialidadeEnum.NO_GI)))
            .isInstanceOf(BadRequestException.class)
            .hasMessageContaining("No-Gi");

        var comWrestling = List.of(m(ModalidadeEnum.KARATE, "PRETA", 5), m(ModalidadeEnum.WRESTLING, null, 2));
        ModalidadesDoProfessor.validarEspecialidades(comWrestling, Set.of(EspecialidadeEnum.NO_GI));
    }

    @Test
    void aplicarGravaEmOrdemEMantemAsColunasAntigas() {
        ProfessorProfileEntity perfil = new ProfessorProfileEntity();
        perfil.setModalidades(new java.util.LinkedHashSet<>());
        var judo = m(ModalidadeEnum.JUDO, "ROXA", 6);
        judo.setEquipeLinhagem("Kodokan");
        var jiu = m(ModalidadeEnum.JIU_JITSU, "VERMELHA_E_BRANCA", 30);

        ModalidadesDoProfessor.aplicar(perfil, List.of(judo, jiu));

        assertThat(perfil.getModalidades()).extracting(ProfessorModalidadeEntity::getOrdem).containsExactly(0, 1);
        assertThat(perfil.getModalidades()).allMatch(e -> e.getProfessor() == perfil);
        assertThat(perfil.getFaixa()).isEqualTo(FaixaEnum.CORAL);
        assertThat(perfil.getTempoExperienciaAnos()).isEqualTo(30);
        assertThat(perfil.getEquipeLinhagem()).isEqualTo("Kodokan");

        ModalidadesDoProfessor.aplicar(perfil, List.of(m(ModalidadeEnum.BOXE, null, 2)));
        assertThat(perfil.getModalidades()).hasSize(1);
        assertThat(perfil.getFaixa()).isNull();
        assertThat(perfil.getEquipeLinhagem()).isNull();
    }
}
