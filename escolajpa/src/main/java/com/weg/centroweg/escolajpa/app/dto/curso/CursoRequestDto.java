package com.weg.centroweg.escolajpa.app.dto.curso;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record CursoRequestDto(

        @NotBlank(message = "O nome do curso é obrigatório.")
        String nome,

        @Positive(message = "A carga horária do curso deve ser um número maior que 0.")
        int cargaHoraria
) {
}
