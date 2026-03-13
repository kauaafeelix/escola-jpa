package com.weg.centroweg.escolajpa.app.mapper.aluno;

import com.weg.centroweg.escolajpa.app.dto.aluno.AlunoRequestDto;
import com.weg.centroweg.escolajpa.app.dto.aluno.AlunoResponseDto;
import com.weg.centroweg.escolajpa.domain.entity.Aluno;
import org.springframework.stereotype.Component;

@Component
public class AlunoMapper {


    public Aluno toEntity(AlunoRequestDto request){

        return new Aluno (
                request.nome(),
                request.email()
        );
    }

    public AlunoResponseDto toDto(Aluno aluno){
        return new AlunoResponseDto(
                aluno.getId(),
                aluno.getNome(),
                aluno.getEmail()
        );
    }
}
