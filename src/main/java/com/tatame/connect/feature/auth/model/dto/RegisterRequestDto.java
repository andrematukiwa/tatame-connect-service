package com.tatame.connect.feature.auth.model.dto;

import com.tatame.connect.feature.user.model.domain.TipoUsuarioEnum;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RegisterRequestDto {

    @NotBlank
    @Email
    private String email;

    @NotBlank
    @Size(min = 8, message = "a senha deve ter ao menos 8 caracteres")
    private String password;

    @NotNull
    private TipoUsuarioEnum tipo;
}
