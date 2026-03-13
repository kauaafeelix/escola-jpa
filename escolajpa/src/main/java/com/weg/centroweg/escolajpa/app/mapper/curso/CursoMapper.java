package com.weg.centroweg.escolajpa.app.mapper.curso;

import com.weg.centroweg.escolajpa.app.dto.curso.CursoRequestDto;
import com.weg.centroweg.escolajpa.app.dto.curso.CursoResponseDto;
import com.weg.centroweg.escolajpa.domain.entity.Curso;
import com.weg.centroweg.escolajpa.domain.entity.Curso;
import org.springframework.stereotype.Component;

@Component
public class CursoMapper {

    public Curso toEntity(CursoRequestDto request){

        return new Curso (
                request.nome(),
                request.cargaHoraria()
        );
    }

    public CursoResponseDto toDto(Curso curso){
        return new CursoResponseDto(
                curso.getId(),
                curso.getNome(),
                curso.getCargaHoraria()
        );
    }
}
