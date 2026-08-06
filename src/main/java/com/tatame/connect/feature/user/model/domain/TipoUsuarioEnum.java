package com.tatame.connect.feature.user.model.domain;

/**
 * Perfil único e imutável do usuário após a criação da conta.
 * Não existe conta dual (professor + academia).
 */
public enum TipoUsuarioEnum {
    PROFESSOR,
    ACADEMIA,
}
