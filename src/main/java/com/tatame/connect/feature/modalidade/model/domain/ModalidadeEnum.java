package com.tatame.connect.feature.modalidade.model.domain;

import static com.tatame.connect.feature.modalidade.model.domain.GrupoModalidadeEnum.FAIXA;
import static com.tatame.connect.feature.modalidade.model.domain.GrupoModalidadeEnum.GRADUACAO;
import static com.tatame.connect.feature.modalidade.model.domain.GrupoModalidadeEnum.SEM_GRADUACAO;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.IntStream;
import lombok.Getter;

/**
 * Catálogo fechado de modalidades e graduações (fonte única: o front lê por GET /modalidades).
 * A ordem das constantes é a ordem de exibição; as dez primeiras são as de maior demanda e
 * aparecem em destaque. Para mudar uma graduação já gravada no banco, crie uma migração.
 */
@Getter
public enum ModalidadeEnum {

    JIU_JITSU("Jiu-Jítsu", FAIXA, true, true, null,
        faixas("BRANCA", "AZUL", "ROXA", "MARROM", "PRETA", "VERMELHA_E_PRETA", "VERMELHA_E_BRANCA", "VERMELHA")),
    MUAY_THAI("Muay Thai", SEM_GRADUACAO, true, false,
        "Sem faixa tradicional. Algumas organizações usam prajiads coloridos.", List.of()),
    BOXE("Boxe", SEM_GRADUACAO, true, false, null, List.of()),
    JUDO("Judô", FAIXA, true, false, null,
        faixas("BRANCA", "CINZA", "AZUL", "AMARELA", "LARANJA", "VERDE", "ROXA", "MARROM", "PRETA", "CORAL", "VERMELHA")),
    KARATE("Karatê", FAIXA, true, false, null,
        faixas("BRANCA", "AMARELA", "LARANJA", "VERDE", "AZUL", "ROXA", "MARROM", "PRETA")),
    MMA("MMA", SEM_GRADUACAO, true, true, null, List.of()),
    KICKBOXING("Kickboxing", FAIXA, true, false, "A sequência de faixas varia por federação.",
        faixas("BRANCA", "AMARELA", "LARANJA", "VERDE", "AZUL", "MARROM", "PRETA")),
    TAEKWONDO("Taekwondo", FAIXA, true, false, null,
        faixas("BRANCA", "AMARELA", "VERDE", "AZUL", "VERMELHA", "PRETA")),
    CAPOEIRA("Capoeira", GRADUACAO, true, false, "As cores das cordas variam por grupo.",
        titulos("Aluno (cordas de aluno)", "Graduado", "Instrutor", "Professor", "Contramestre", "Mestre")),
    KRAV_MAGA("Krav Maga", FAIXA, true, false, "A sequência de faixas varia por organização.",
        faixas("BRANCA", "AMARELA", "LARANJA", "VERDE", "AZUL", "MARROM", "PRETA")),

    HAPKIDO("Hapkido", FAIXA, false, false, "A sequência de faixas varia por organização.",
        faixas("BRANCA", "AMARELA", "VERDE", "AZUL", "VERMELHA", "MARROM", "PRETA")),
    KUNG_FU("Kung Fu", FAIXA, false, false, "A sequência de faixas varia por estilo.",
        faixas("BRANCA", "AMARELA", "LARANJA", "VERDE", "AZUL", "ROXA", "MARROM", "PRETA")),
    AIKIDO("Aikido", GRADUACAO, false, false, null, kyuDan(6, 8)),
    KENDO("Kendo", GRADUACAO, false, false, null, kyuDan(6, 8)),
    NINJUTSU("Ninjutsu", GRADUACAO, false, false, "Graduação da Bujinkan.", kyuDan(9, 15)),
    WING_CHUN("Wing Chun", GRADUACAO, false, false, "Os níveis variam por linhagem.",
        titulos("Estudante", "Técnico", "Instrutor", "Mestre")),
    KENJUTSU("Kenjutsu", GRADUACAO, false, false, "Licenças das escolas tradicionais.",
        titulos("Mokuroku", "Menkyo", "Menkyo Kaiden")),
    SAVATE("Savate", GRADUACAO, false, false, null, List.of(
        Graduacao.comCores("LUVA_AZUL", "Luva Azul", "#1f5fbf"),
        Graduacao.comCores("LUVA_VERDE", "Luva Verde", "#2e9b48"),
        Graduacao.comCores("LUVA_VERMELHA", "Luva Vermelha", "#c8102e"),
        Graduacao.comCores("LUVA_BRANCA", "Luva Branca", "#f2f2f2"),
        Graduacao.comCores("LUVA_AMARELA", "Luva Amarela", "#f2c200"),
        Graduacao.comCores("LUVA_PRATA", "Luva Prata", "#b8bcc4"))),
    SUMO("Sumô", GRADUACAO, false, false, null,
        titulos("Jonokuchi", "Jonidan", "Sandanme", "Makushita", "Jūryō", "Maegashira",
            "Komusubi", "Sekiwake", "Ōzeki", "Yokozuna")),
    WRESTLING("Wrestling", SEM_GRADUACAO, false, true, null, List.of()),
    SAMBO("Sambo", SEM_GRADUACAO, false, true, null, List.of()),
    SANDA("Sanda", SEM_GRADUACAO, false, false, null, List.of()),
    ESGRIMA("Esgrima", SEM_GRADUACAO, false, false, null, List.of()),

    OUTRA("Outra", GrupoModalidadeEnum.OUTRA, false, false, "Use só se a sua arte não estiver na lista.", List.of());

    private final String nome;
    private final GrupoModalidadeEnum grupo;
    /** Aparece em destaque no cadastro e na busca. */
    private final boolean destaque;
    /** Luta agarrada: libera a especialidade No-Gi. */
    private final boolean grappling;
    /** Dica mostrada junto da graduação (ou null). */
    private final String observacao;
    private final List<Graduacao> graduacoes;

    ModalidadeEnum(
        String nome, GrupoModalidadeEnum grupo, boolean destaque, boolean grappling,
        String observacao, List<Graduacao> graduacoes
    ) {
        this.nome = nome;
        this.grupo = grupo;
        this.destaque = destaque;
        this.grappling = grappling;
        this.observacao = observacao;
        this.graduacoes = List.copyOf(graduacoes);
    }

    /** Graduação do catálogo desta modalidade, se o código existir nela. */
    public Optional<Graduacao> graduacao(String codigo) {
        return graduacoes.stream().filter(g -> g.codigo().equals(codigo)).findFirst();
    }

    /** Códigos da graduação informada para cima (inclusive), para o filtro "graduação mínima". */
    public List<String> graduacoesAPartirDe(String codigoMinimo) {
        int inicio = IntStream.range(0, graduacoes.size())
            .filter(i -> graduacoes.get(i).codigo().equals(codigoMinimo))
            .findFirst()
            .orElseThrow(() -> new IllegalArgumentException(codigoMinimo));
        return graduacoes.subList(inicio, graduacoes.size()).stream().map(Graduacao::codigo).toList();
    }

    /** Pede graduação do catálogo (faixa, kyu/dan ou título). */
    public boolean exigeGraduacao() {
        return grupo == FAIXA || grupo == GRADUACAO;
    }

    private static List<Graduacao> faixas(String... codigos) {
        return Arrays.stream(codigos).map(Faixa::valueOf).map(Faixa::graduacao).toList();
    }

    private static List<Graduacao> titulos(String... nomes) {
        return Arrays.stream(nomes).map(Graduacao::titulo).toList();
    }

    private static List<Graduacao> kyuDan(int primeiroKyu, int ultimoDan) {
        List<Graduacao> lista = new ArrayList<>();
        for (int kyu = primeiroKyu; kyu >= 1; kyu--) {
            lista.add(new Graduacao("KYU_" + kyu, kyu + "º Kyu", List.of()));
        }
        for (int dan = 1; dan <= ultimoDan; dan++) {
            lista.add(new Graduacao("DAN_" + dan, dan + "º Dan", List.of()));
        }
        return lista;
    }

    /** Cores de faixa usadas pelas modalidades do grupo FAIXA. */
    private enum Faixa {
        BRANCA("Branca", "#f2f2f2"),
        CINZA("Cinza", "#8e8e93"),
        AMARELA("Amarela", "#f2c200"),
        LARANJA("Laranja", "#f07c1b"),
        VERDE("Verde", "#2e9b48"),
        AZUL("Azul", "#1f5fbf"),
        ROXA("Roxa", "#6b3fa0"),
        MARROM("Marrom", "#6b4226"),
        PRETA("Preta", "#111111"),
        VERMELHA("Vermelha", "#c8102e"),
        CORAL("Coral", "#c8102e", "#f2f2f2"),
        VERMELHA_E_PRETA("Vermelha e Preta", "#c8102e", "#111111"),
        VERMELHA_E_BRANCA("Vermelha e Branca", "#c8102e", "#f2f2f2");

        private final String nome;
        private final String[] cores;

        Faixa(String nome, String... cores) {
            this.nome = nome;
            this.cores = cores;
        }

        Graduacao graduacao() {
            return Graduacao.comCores(name(), nome, cores);
        }
    }
}
