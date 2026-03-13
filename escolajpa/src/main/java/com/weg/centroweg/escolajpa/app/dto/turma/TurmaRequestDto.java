package com.weg.centroweg.escolajpa.app.dto.turma;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record TurmaRequestDto(

        @NotBlank(message = "O nome da turma é obrigatório")
        String nome,

        @Positive(message = "O ID do curso deve ser um número positivo")
        @NotNull(message = "O ID do curso é obrigatório")
        Long cursoId,

        @Positive(message = "O ID do professor deve ser um número positivo")
        @NotNull(message = "O ID do professor é obrigatório")
        Long professorId
) {
}
