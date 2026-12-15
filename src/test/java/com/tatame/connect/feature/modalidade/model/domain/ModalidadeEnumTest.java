package com.tatame.connect.feature.modalidade.model.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;

class ModalidadeEnumTest {

    @Test
    void catalogoEhCoerente() {
        for (ModalidadeEnum m : ModalidadeEnum.values()) {
            List<String> codigos = m.getGraduacoes().stream().map(Graduacao::codigo).toList();
            assertThat(codigos).as("códigos repetidos em %s", m).doesNotHaveDuplicates();
            assertThat(codigos).as("códigos de %s cabem na coluna", m).allMatch(c -> c.length() <= 60);
            assertThat(m.exigeGraduacao()).as("%s: graduação obrigatória só com lista", m)
                .isEqualTo(!m.getGraduacoes().isEmpty());
            if (m.getGrupo() == GrupoModalidadeEnum.FAIXA) {
                assertThat(m.getGraduacoes()).as("faixas de %s têm cor", m).allMatch(g -> !g.cores().isEmpty());
            }
        }
    }

    @Test
    void dezModalidadesEmDestaqueNaFrente() {
        List<ModalidadeEnum> destaques = Arrays.stream(ModalidadeEnum.values()).filter(ModalidadeEnum::isDestaque).toList();
        assertThat(destaques).hasSize(10);
        assertThat(Arrays.asList(ModalidadeEnum.values()).subList(0, 10)).isEqualTo(destaques);
        assertThat(destaques.getFirst()).isEqualTo(ModalidadeEnum.JIU_JITSU);
    }

    @Test
    void graduacaoMinimaTrazAQuelaEAsAcima() {
        assertThat(ModalidadeEnum.JUDO.graduacoesAPartirDe("PRETA")).containsExactly("PRETA", "CORAL", "VERMELHA");
        assertThat(ModalidadeEnum.AIKIDO.graduacoesAPartirDe("KYU_1")).startsWith("KYU_1", "DAN_1").endsWith("DAN_8");
        assertThatThrownBy(() -> ModalidadeEnum.KARATE.graduacoesAPartirDe("CORAL"))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void codigoDeTituloSemAcentoNemEspaco() {
        assertThat(Graduacao.codigoDe("Jūryō")).isEqualTo("JURYO");
        assertThat(Graduacao.codigoDe("Menkyo Kaiden")).isEqualTo("MENKYO_KAIDEN");
        assertThat(Graduacao.codigoDe("Aluno (cordas de aluno)")).isEqualTo("ALUNO_CORDAS_DE_ALUNO");
        assertThat(ModalidadeEnum.SUMO.graduacao("OZEKI")).isPresent();
    }

    @Test
    void ninjutsuVaiDoNonoKyuAoDecimoQuintoDan() {
        List<Graduacao> g = ModalidadeEnum.NINJUTSU.getGraduacoes();
        assertThat(g).hasSize(24);
        assertThat(g.getFirst().nome()).isEqualTo("9º Kyu");
        assertThat(g.getLast().nome()).isEqualTo("15º Dan");
    }
}
