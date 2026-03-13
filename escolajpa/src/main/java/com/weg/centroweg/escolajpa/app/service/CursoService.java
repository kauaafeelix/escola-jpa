package com.weg.centroweg.escolajpa.app.service;

import com.weg.centroweg.escolajpa.app.dto.curso.CursoRequestDto;
import com.weg.centroweg.escolajpa.app.dto.curso.CursoResponseDto;
import com.weg.centroweg.escolajpa.app.mapper.curso.CursoMapper;
import com.weg.centroweg.escolajpa.domain.entity.Curso;
import com.weg.centroweg.escolajpa.domain.repository.CursoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class CursoService {

    private final CursoRepository repository;

    private final CursoMapper mapper;


    public CursoResponseDto save (CursoRequestDto request){
        Curso curso = mapper.toEntity(request);

        repository.save(curso);

        return mapper.toDto(curso);
    }

    public CursoResponseDto findById (Long id){
        Curso curso = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Curso não encontrado"));

        return mapper.toDto(curso);
    }

    public List<CursoResponseDto> findAll(){

        return repository.findAll()
                .stream()
                .map(mapper::toDto)
                .toList();
    }

    public CursoResponseDto update (Long id, CursoRequestDto request){
        Curso curso = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Curso não encontrado"));

        curso.setNome(request.nome());
        curso.setCargaHoraria(request.cargaHoraria());

        repository.save(curso);

        return mapper.toDto(curso);
    }

    public void delete (Long id) {
        Curso curso = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Curso não encontrado"));

        repository.delete(curso);
    }
}
