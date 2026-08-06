package com.tatame.connect.feature.professor.repository;

import com.tatame.connect.feature.professor.model.domain.EspecialidadeEnum;
import com.tatame.connect.feature.professor.model.domain.FaixaEnum;
import com.tatame.connect.feature.professor.repository.entity.ProfessorProfileEntity;
import jakarta.persistence.criteria.Predicate;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.util.StringUtils;

public final class ProfessorProfileSpecifications {

    private ProfessorProfileSpecifications() {
    }

    public static Specification<ProfessorProfileEntity> withFilters(
        String cidade,
        FaixaEnum faixaMinima,
        EspecialidadeEnum especialidade,
        BigDecimal valorMin,
        BigDecimal valorMax
    ) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (StringUtils.hasText(cidade)) {
                predicates.add(cb.equal(cb.lower(root.get("cidade")), cidade.toLowerCase()));
            }

            if (faixaMinima != null) {
                List<FaixaEnum> elegiveis = Arrays
                    .stream(FaixaEnum.values())
                    .filter(faixa -> faixa.ordinal() >= faixaMinima.ordinal())
                    .toList();
                predicates.add(root.get("faixa").in(elegiveis));
            }

            if (especialidade != null) {
                predicates.add(cb.isMember(especialidade, root.get("especialidades")));
            }

            if (valorMin != null) {
                predicates.add(cb.ge(root.get("valorPretendido"), valorMin));
            }

            if (valorMax != null) {
                predicates.add(cb.le(root.get("valorPretendido"), valorMax));
            }

            if (query != null) {
                query.distinct(true);
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
