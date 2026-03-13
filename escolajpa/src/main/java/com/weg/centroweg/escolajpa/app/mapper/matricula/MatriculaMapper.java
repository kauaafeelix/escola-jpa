package com.weg.centroweg.escolajpa.app.mapper.matricula;


import com.weg.centroweg.escolajpa.app.dto.matricula.MatriculaRequestDto;
import com.weg.centroweg.escolajpa.app.dto.matricula.MatriculaResponseDto;
import com.weg.centroweg.escolajpa.domain.entity.Matricula;
import org.springframework.stereotype.Component;

@Component
public class MatriculaMapper {

    public Matricula toEntity(MatriculaRequestDto request){

        return new Matricula (
                request.alunoId(),
                request.turmaId()
        );
    }

    public MatriculaResponseDto toDto(Matricula matricula){
        return new MatriculaResponseDto(
                matricula.getId(),
                matricula.getAlunoId(),
                matricula.getTurmaId()
        );
    }
}
