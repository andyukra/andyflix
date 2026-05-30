package com.andy.movies_service.dto;

import com.andy.movies_service.entity.enums.Genre;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record MovieDtoReq(
        @NotBlank(message = "Falta el título")
        @Size(min = 3, max = 50, message = "Mínimo 3 caractéres y máximo 50 título")
        String title,

        @NotBlank(message = "Falta la descripción")
        @Size(min = 3, max = 350, message = "Mínimo 10 caractéres y máximo 350 Descripción")
        String description,

        @NotBlank(message = "Falta el link de la imágen")
        @Size(min = 10, max = 350, message = "Mínimo 10 caractéres y máximo 150 imágen")
        @Pattern(
                regexp = "(jpg|jpeg|png|webp|avif|bmp)$",
                flags = Pattern.Flag.CASE_INSENSITIVE,
                message = "El link de la imágen es inválido"
        )
        String image,


        LocalDate release,

        //@Pattern(regexp ="^(romance|drama|terror|comedia|historico|ficcion|documental|aventura|fantasia)$", flags = Pattern.Flag.CASE_INSENSITIVE, message = "Seleccione un genero correcto")
        Genre genre,

        @NotNull(message = "Falta el rating (del 1 al 5)")
        @Min(value = 1, message = "Rating mínimo 1")
        @Max(value = 5, message = "Rating máximo 5")
        Short rating
) {
}
