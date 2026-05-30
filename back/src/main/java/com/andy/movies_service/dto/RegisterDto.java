package com.andy.movies_service.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterDto(
        @NotBlank(message = "Falta el nombre de usuario")
        @Size(min = 3, max = 50, message = "Mínimo 3 caractéres y máximo 50 nombre usuario")
        String username,
        @NotBlank(message = "Falta la contraseña")
        @Size(min = 3, max = 50, message = "Mínimo 3 caractéres y máximo 50 contraseña")
        String password,
        @NotBlank(message = "Falta el email")
        @Size(min = 3, max = 50, message = "Mínimo 3 caractéres y máximo 50 email")
        String email
) {
}
