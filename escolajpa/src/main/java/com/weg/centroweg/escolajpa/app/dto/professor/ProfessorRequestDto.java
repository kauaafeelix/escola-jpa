package com.weg.centroweg.escolajpa.app.dto.professor;

import jakarta.validation.constraints.NotBlank;

public record  ProfessorRequestDto(

        @NotBlank(message = "O nome do professor é obrigatório")
        String nome,

        @NotBlank(message = "A especialidade do professor é obrigatória")
        String especialidade
) {
}
