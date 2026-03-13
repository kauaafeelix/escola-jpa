package com.weg.centroweg.escolajpa.app.service;

import com.weg.centroweg.escolajpa.app.dto.matricula.MatriculaRequestDto;
import com.weg.centroweg.escolajpa.app.dto.matricula.MatriculaResponseDto;
import com.weg.centroweg.escolajpa.app.mapper.matricula.MatriculaMapper;
import com.weg.centroweg.escolajpa.domain.entity.Matricula;
import com.weg.centroweg.escolajpa.domain.repository.MatriculaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class MatriculaService {

    private final MatriculaRepository repository;

    private final MatriculaMapper mapper;


    public MatriculaResponseDto save (MatriculaRequestDto request){
        Matricula matricula = mapper.toEntity(request);

        repository.save(matricula);

        return mapper.toDto(matricula);
    }

    public MatriculaResponseDto findById (Long id){
        Matricula matricula = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Matricula não encontrado"));

        return mapper.toDto(matricula);
    }

    public List<MatriculaResponseDto> findAll(){

        return repository.findAll()
                .stream()
                .map(mapper::toDto)
                .toList();
    }

    public MatriculaResponseDto update (Long id, MatriculaRequestDto request){
        Matricula matricula = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Matricula não encontrado"));

        matricula.setAlunoId(request.alunoId());
        matricula.setTurmaId(request.turmaId());

        repository.save(matricula);

        return mapper.toDto(matricula);
    }

    public void delete (Long id) {
        Matricula matricula = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Matricula não encontrado"));

        repository.delete(matricula);
    }
}
