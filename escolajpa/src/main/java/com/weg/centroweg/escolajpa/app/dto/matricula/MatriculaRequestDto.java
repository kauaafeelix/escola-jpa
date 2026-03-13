package com.weg.centroweg.escolajpa.app.dto.matricula;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record MatriculaRequestDto(

        @Positive(message = "O ID do aluno deve ser um número positivo.")
        @NotNull(message = "O ID do aluno é obrigatório.")
        Long alunoId,

        @Positive(message = "O ID da turma deve ser um número positivo.")
        @NotNull(message = "O ID da turma é obrigatório.")
        Long turmaId
) {
}
