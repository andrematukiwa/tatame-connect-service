package com.tatame.connect.feature.professor.service.impl;

import com.tatame.connect.exception.base.BadRequestException;
import com.tatame.connect.feature.modalidade.model.domain.GrupoModalidadeEnum;
import com.tatame.connect.feature.modalidade.model.domain.ModalidadeEnum;
import com.tatame.connect.feature.professor.model.domain.EspecialidadeEnum;
import com.tatame.connect.feature.professor.model.domain.FaixaEnum;
import com.tatame.connect.feature.professor.model.dto.ProfessorModalidadeRequestDto;
import com.tatame.connect.feature.professor.repository.entity.ProfessorModalidadeEntity;
import com.tatame.connect.feature.professor.repository.entity.ProfessorProfileEntity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

/** Regras das modalidades do professor: validação contra o catálogo e gravação no perfil. */
final class ModalidadesDoProfessor {

    private ModalidadesDoProfessor() {}

    /**
     * Valida e normaliza as modalidades enviadas. Sem a lista (site antigo), usa a faixa,
     * a experiência e a equipe de antes como uma modalidade de Jiu-Jítsu.
     */
    static List<ProfessorModalidadeRequestDto> resolver(
        List<ProfessorModalidadeRequestDto> modalidades,
        FaixaEnum faixaLegada,
        Integer tempoLegado,
        String equipeLegada
    ) {
        if (modalidades == null || modalidades.isEmpty()) {
            if (faixaLegada == null || tempoLegado == null) {
                throw new BadRequestException("Informe ao menos uma modalidade");
            }
            modalidades = List.of(ProfessorModalidadeRequestDto.builder()
                .modalidade(ModalidadeEnum.JIU_JITSU)
                .graduacao(faixaLegada == FaixaEnum.CORAL ? "VERMELHA_E_PRETA" : faixaLegada.name())
                .tempoExperienciaAnos(tempoLegado)
                .equipeLinhagem(equipeLegada)
                .build());
        }

        Set<String> vistas = new HashSet<>();
        List<ProfessorModalidadeRequestDto> resultado = new ArrayList<>();
        for (ProfessorModalidadeRequestDto item : modalidades) {
            ProfessorModalidadeRequestDto normalizada = normalizar(item);
            String chave = normalizada.getModalidade() == ModalidadeEnum.OUTRA
                ? "OUTRA:" + normalizada.getNomeOutra().toLowerCase(Locale.ROOT)
                : normalizada.getModalidade().name();
            if (!vistas.add(chave)) {
                throw new BadRequestException("A modalidade " + nomeDe(normalizada) + " foi informada mais de uma vez");
            }
            resultado.add(normalizada);
        }
        return resultado;
    }

    /** No-Gi só faz sentido para luta agarrada. */
    static void validarEspecialidades(
        Collection<ProfessorModalidadeRequestDto> modalidades,
        Set<EspecialidadeEnum> especialidades
    ) {
        boolean temGrappling = modalidades.stream().anyMatch(m -> m.getModalidade().isGrappling());
        if (especialidades != null && especialidades.contains(EspecialidadeEnum.NO_GI) && !temGrappling) {
            String grappling = Arrays.stream(ModalidadeEnum.values())
                .filter(ModalidadeEnum::isGrappling)
                .map(ModalidadeEnum::getNome)
                .collect(Collectors.joining(", "));
            throw new BadRequestException("A especialidade No-Gi so vale para luta agarrada (" + grappling + ")");
        }
    }

    /**
     * Troca as modalidades do perfil e mantém preenchidas as colunas antigas (faixa, experiência e
     * equipe) com uma cópia, para que uma volta de versão da API não quebre.
     */
    static void aplicar(ProfessorProfileEntity perfil, List<ProfessorModalidadeRequestDto> modalidades) {
        perfil.getModalidades().clear();
        for (int ordem = 0; ordem < modalidades.size(); ordem++) {
            ProfessorModalidadeRequestDto m = modalidades.get(ordem);
            perfil.getModalidades().add(ProfessorModalidadeEntity.builder()
                .professor(perfil)
                .ordem(ordem)
                .modalidade(m.getModalidade())
                .nomeOutra(m.getNomeOutra())
                .graduacao(m.getGraduacao())
                .tempoExperienciaAnos(m.getTempoExperienciaAnos())
                .equipeLinhagem(m.getEquipeLinhagem())
                .cartelVitorias(m.getCartelVitorias())
                .cartelDerrotas(m.getCartelDerrotas())
                .cartelEmpates(m.getCartelEmpates())
                .titulos(m.getTitulos())
                .build());
        }

        perfil.setFaixa(modalidades.stream()
            .filter(m -> m.getModalidade() == ModalidadeEnum.JIU_JITSU)
            .findFirst()
            .map(m -> faixaLegada(m.getGraduacao()))
            .orElse(null));
        perfil.setTempoExperienciaAnos(modalidades.stream()
            .map(ProfessorModalidadeRequestDto::getTempoExperienciaAnos)
            .max(Comparator.naturalOrder())
            .orElse(null));
        perfil.setEquipeLinhagem(modalidades.stream()
            .map(ProfessorModalidadeRequestDto::getEquipeLinhagem)
            .filter(Objects::nonNull)
            .findFirst()
            .orElse(null));
    }

    /** Faixa de Jiu-Jítsu no formato antigo (as três faixas vermelhas eram "Coral"). */
    static FaixaEnum faixaLegada(String graduacaoJiuJitsu) {
        if (graduacaoJiuJitsu == null) {
            return null;
        }
        return switch (graduacaoJiuJitsu) {
            case "VERMELHA_E_PRETA", "VERMELHA_E_BRANCA", "VERMELHA" -> FaixaEnum.CORAL;
            default -> FaixaEnum.valueOf(graduacaoJiuJitsu);
        };
    }

    private static ProfessorModalidadeRequestDto normalizar(ProfessorModalidadeRequestDto item) {
        ModalidadeEnum modalidade = item.getModalidade();
        String graduacao = textoOuNulo(item.getGraduacao());
        String nomeOutra = textoOuNulo(item.getNomeOutra());

        if (modalidade.getGrupo() == GrupoModalidadeEnum.OUTRA) {
            if (nomeOutra == null) {
                throw new BadRequestException("Informe o nome da modalidade");
            }
        } else {
            nomeOutra = null;
            if (modalidade.exigeGraduacao()) {
                if (graduacao == null) {
                    throw new BadRequestException("Informe a graduacao em " + modalidade.getNome());
                }
                if (modalidade.graduacao(graduacao).isEmpty()) {
                    throw new BadRequestException("Graduacao invalida para " + modalidade.getNome() + ": " + graduacao);
                }
            } else if (graduacao != null) {
                throw new BadRequestException(modalidade.getNome() + " nao tem graduacao por faixas");
            }
        }

        return ProfessorModalidadeRequestDto.builder()
            .modalidade(modalidade)
            .nomeOutra(nomeOutra)
            .graduacao(graduacao)
            .tempoExperienciaAnos(item.getTempoExperienciaAnos())
            .equipeLinhagem(textoOuNulo(item.getEquipeLinhagem()))
            .cartelVitorias(item.getCartelVitorias())
            .cartelDerrotas(item.getCartelDerrotas())
            .cartelEmpates(item.getCartelEmpates())
            .titulos(textoOuNulo(item.getTitulos()))
            .build();
    }

    private static String nomeDe(ProfessorModalidadeRequestDto m) {
        return m.getModalidade() == ModalidadeEnum.OUTRA ? m.getNomeOutra() : m.getModalidade().getNome();
    }

    private static String textoOuNulo(String valor) {
        return valor == null || valor.isBlank() ? null : valor.trim();
    }
}
