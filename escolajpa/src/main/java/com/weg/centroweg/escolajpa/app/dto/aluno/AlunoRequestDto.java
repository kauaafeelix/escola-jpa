package com.weg.centroweg.escolajpa.app.dto.aluno;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record AlunoRequestDto(
        @NotBlank(message = "O nome do aluno é obrigatório")
        String nome,

        @Email(message = "O email do aluno deve ser válido")
        @NotBlank(message = "O email do aluno é obrigatório")
        String email
) {
}
