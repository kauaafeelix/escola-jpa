package com.weg.centroweg.escolajpa.app.service;

import com.weg.centroweg.escolajpa.app.dto.turma.TurmaRequestDto;
import com.weg.centroweg.escolajpa.app.dto.turma.TurmaResponseDto;
import com.weg.centroweg.escolajpa.app.mapper.turma.TurmaMapper;
import com.weg.centroweg.escolajpa.domain.entity.Turma;
import com.weg.centroweg.escolajpa.domain.repository.TurmaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class TurmaService {

    private final TurmaRepository repository;
    private final TurmaMapper mapper;

    public TurmaResponseDto save (TurmaRequestDto request){
        Turma turma = mapper.toEntity(request);

        repository.save(turma);

        return mapper.toDto(turma);
    }

    public TurmaResponseDto findById (Long id){
        Turma turma = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Turma não encontrado"));

        return mapper.toDto(turma);
    }

    public List<TurmaResponseDto> findAll(){

        return repository.findAll()
                .stream()
                .map(mapper::toDto)
                .toList();
    }

    public TurmaResponseDto update (Long id, TurmaRequestDto request){
        Turma turma = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Turma não encontrado"));

        turma.setNome(request.nome());
        turma.setCursoId(request.cursoId());
        turma.setProfessorId(request.professorId());

        repository.save(turma);

        return mapper.toDto(turma);
    }

    public void delete (Long id) {
        Turma turma = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Turma não encontrado"));

        repository.delete(turma);
    }
}
