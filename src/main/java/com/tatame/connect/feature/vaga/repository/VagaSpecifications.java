package com.tatame.connect.feature.vaga.repository;

import com.tatame.connect.feature.professor.model.domain.EspecialidadeEnum;
import com.tatame.connect.feature.professor.model.domain.FaixaEnum;
import com.tatame.connect.feature.vaga.model.domain.StatusVagaEnum;
import com.tatame.connect.feature.vaga.repository.entity.VagaEntity;
import jakarta.persistence.criteria.Predicate;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.domain.Specification;

public final class VagaSpecifications {

    private VagaSpecifications() {
    }

    /**
     * @param academiaIdsNaCidade quando a busca filtra por cidade, contém os
     *     userId das academias localizadas nessa cidade (resolvidos pelo
     *     service via AcademiaProfileRepository, já que Vaga não guarda a
     *     cidade diretamente — ela pertence ao perfil da academia).
     */
    public static Specification<VagaEntity> withFilters(
        List<UUID> academiaIdsNaCidade,
        FaixaEnum faixaMinima,
        EspecialidadeEnum especialidade,
        BigDecimal valorMin,
        BigDecimal valorMax,
        StatusVagaEnum status
    ) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (academiaIdsNaCidade != null) {
                predicates.add(root.get("academiaId").in(academiaIdsNaCidade));
            }

            if (faixaMinima != null) {
                List<FaixaEnum> elegiveis = Arrays
                    .stream(FaixaEnum.values())
                    .filter(faixa -> faixa.ordinal() <= faixaMinima.ordinal())
                    .toList();
                predicates.add(root.get("faixaMinima").in(elegiveis));
            }

            if (especialidade != null) {
                predicates.add(cb.isMember(especialidade, root.get("especialidades")));
            }

            if (valorMin != null) {
                predicates.add(cb.ge(root.get("valorOferecido"), valorMin));
            }

            if (valorMax != null) {
                predicates.add(cb.le(root.get("valorOferecido"), valorMax));
            }

            if (status != null) {
                predicates.add(cb.equal(root.get("status"), status));
            }

            if (query != null) {
                query.distinct(true);
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
