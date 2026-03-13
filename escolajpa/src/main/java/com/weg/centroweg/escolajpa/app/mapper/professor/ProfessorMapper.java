package com.weg.centroweg.escolajpa.app.mapper.professor;


import com.weg.centroweg.escolajpa.app.dto.professor.ProfessorRequestDto;
import com.weg.centroweg.escolajpa.app.dto.professor.ProfessorResponseDto;
import com.weg.centroweg.escolajpa.domain.entity.Professor;
import org.springframework.stereotype.Component;

@Component
public class ProfessorMapper {

    public Professor toEntity(ProfessorRequestDto request){

        return new Professor (
                request.nome(),
                request.especialidade()
        );
    }

    public ProfessorResponseDto toDto(Professor professor){
        return new ProfessorResponseDto(
                professor.getId(),
                professor.getNome(),
                professor.getEspecialidade()
        );
    }
}
