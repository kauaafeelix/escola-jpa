package com.weg.centroweg.escolajpa.app.dto.turma;

public record TurmaResponseDto(
        Long id,
        String nome,
        Long cursoId,
        Long professorId
) {
}
