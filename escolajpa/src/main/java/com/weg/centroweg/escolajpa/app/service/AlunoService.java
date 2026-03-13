package com.weg.centroweg.escolajpa.app.service;

import com.weg.centroweg.escolajpa.app.dto.aluno.AlunoRequestDto;
import com.weg.centroweg.escolajpa.app.dto.aluno.AlunoResponseDto;
import com.weg.centroweg.escolajpa.app.mapper.aluno.AlunoMapper;
import com.weg.centroweg.escolajpa.domain.entity.Aluno;
import com.weg.centroweg.escolajpa.domain.repository.AlunoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class AlunoService {

    private final AlunoRepository repository;
    private final AlunoMapper mapper;


    public AlunoResponseDto save (AlunoRequestDto request){
        Aluno aluno = mapper.toEntity(request);

        repository.save(aluno);

        return mapper.toDto(aluno);
    }

    public AlunoResponseDto findById (Long id){
        Aluno aluno = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado"));

        return mapper.toDto(aluno);
    }

    public List<AlunoResponseDto>findAll(){

        return repository.findAll()
                .stream()
                .map(mapper::toDto)
                .toList();
    }

    public AlunoResponseDto update (Long id, AlunoRequestDto request){
        Aluno aluno = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado"));

        aluno.setNome(request.nome());
        aluno.setEmail(request.email());

        repository.save(aluno);

        return mapper.toDto(aluno);
    }

    public void delete (Long id) {
        Aluno aluno = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado"));

        repository.delete(aluno);
    }
}
