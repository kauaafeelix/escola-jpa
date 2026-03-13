package com.weg.centroweg.escolajpa.app.mapper.turma;

import com.weg.centroweg.escolajpa.app.dto.turma.TurmaRequestDto;
import com.weg.centroweg.escolajpa.app.dto.turma.TurmaResponseDto;
import com.weg.centroweg.escolajpa.domain.entity.Turma;
import org.springframework.stereotype.Component;

@Component
public class TurmaMapper {

    public Turma toEntity(TurmaRequestDto request){

        return new Turma (
                request.nome(),
                request.cursoId(),
                request.professorId()
        );
    }

    public TurmaResponseDto toDto(Turma turma){
        return new TurmaResponseDto(
                turma.getId(),
                turma.getNome(),
                turma.getCursoId(),
                turma.getProfessorId()
        );
    }
}
