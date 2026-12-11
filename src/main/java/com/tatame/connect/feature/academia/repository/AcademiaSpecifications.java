package com.tatame.connect.feature.academia.repository;

import com.tatame.connect.feature.academia.model.dto.AcademiaSearchFilter;
import com.tatame.connect.feature.academia.repository.entity.AcademiaProfileEntity;
import com.tatame.connect.feature.auth.repository.entity.UserEntity;
import jakarta.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.domain.Specification;

public final class AcademiaSpecifications {

    private AcademiaSpecifications() {}

    public static Specification<AcademiaProfileEntity> withFilter(AcademiaSearchFilter filter) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            // Contas desativadas nao aparecem para os professores.
            var usuariosAtivos = query.subquery(UUID.class);
            var user = usuariosAtivos.from(UserEntity.class);
            usuariosAtivos.select(user.get("id")).where(cb.isTrue(user.get("ativo")));
            predicates.add(root.get("userId").in(usuariosAtivos));

            if (filter.nome() != null && !filter.nome().isBlank()) {
                String termo = "%" + escapeLike(filter.nome().trim().toLowerCase()) + "%";
                predicates.add(cb.like(cb.lower(root.get("nomeAcademia")), termo, '\\'));
            }
            if (filter.cidade() != null && !filter.cidade().isBlank()) {
                predicates.add(cb.equal(cb.lower(root.get("cidade")), filter.cidade().trim().toLowerCase()));
            }
            if (filter.tipoEspaco() != null) {
                predicates.add(cb.equal(root.get("tipoEspaco"), filter.tipoEspaco()));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }

    /** Evita que % e _ digitados pelo usuario virem curingas do LIKE. */
    private static String escapeLike(String value) {
        return value.replace("\\", "\\\\").replace("%", "\\%").replace("_", "\\_");
    }
}
