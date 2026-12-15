package com.tatame.connect.feature.professor.repository;

import com.tatame.connect.feature.auth.repository.entity.UserEntity;
import com.tatame.connect.feature.professor.model.dto.ProfessorSearchFilter;
import com.tatame.connect.feature.professor.repository.entity.ProfessorProfileEntity;
import com.tatame.connect.feature.modalidade.model.domain.ModalidadeEnum;
import com.tatame.connect.feature.professor.model.domain.FaixaEnum;
import com.tatame.connect.feature.professor.repository.entity.ProfessorModalidadeEntity;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.jpa.domain.Specification;

public final class ProfessorSpecifications {

    private ProfessorSpecifications() {}

    public static Specification<ProfessorProfileEntity> withFilter(ProfessorSearchFilter filter) {
        return (root, query, cb) -> {
            query.distinct(true);
            List<Predicate> predicates = new ArrayList<>();

            // Contas desativadas nao aparecem para as academias.
            var usuariosAtivos = query.subquery(java.util.UUID.class);
            var user = usuariosAtivos.from(UserEntity.class);
            usuariosAtivos.select(user.get("id")).where(cb.isTrue(user.get("ativo")));
            predicates.add(root.get("userId").in(usuariosAtivos));

            if (filter.cidade() != null && !filter.cidade().isBlank()) {
                predicates.add(cb.equal(cb.lower(root.get("cidade")), filter.cidade().trim().toLowerCase()));
            }
            if (filter.modalidade() != null) {
                Join<ProfessorProfileEntity, ProfessorModalidadeEntity> modalidade = root.join("modalidades");
                predicates.add(cb.equal(modalidade.get("modalidade"), filter.modalidade()));
                if (filter.graduacaoMinima() != null && !filter.graduacaoMinima().isBlank()) {
                    predicates.add(modalidade.get("graduacao").in(
                        filter.modalidade().graduacoesAPartirDe(filter.graduacaoMinima().trim())
                    ));
                }
            }
            if (filter.faixa() != null) {
                // Formato antigo: faixa exata de Jiu-Jítsu (a "Coral" antiga é a Vermelha e Preta).
                Join<ProfessorProfileEntity, ProfessorModalidadeEntity> jiuJitsu = root.join("modalidades");
                predicates.add(cb.equal(jiuJitsu.get("modalidade"), ModalidadeEnum.JIU_JITSU));
                predicates.add(cb.equal(jiuJitsu.get("graduacao"),
                    filter.faixa() == FaixaEnum.CORAL ? "VERMELHA_E_PRETA" : filter.faixa().name()));
            }
            if (filter.especialidade() != null) {
                predicates.add(cb.equal(root.join("especialidades"), filter.especialidade()));
            }
            if (filter.diaSemana() != null) {
                predicates.add(cb.equal(root.join("diasDisponiveis"), filter.diaSemana()));
            }
            if (filter.periodo() != null) {
                predicates.add(cb.equal(root.join("periodosDisponiveis"), filter.periodo()));
            }
            if (filter.valorMin() != null) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("valorPretendido"), filter.valorMin()));
            }
            if (filter.valorMax() != null) {
                predicates.add(cb.lessThanOrEqualTo(root.get("valorPretendido"), filter.valorMax()));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
