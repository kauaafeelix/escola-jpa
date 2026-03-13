package com.weg.centroweg.escolajpa.app.service;

import com.weg.centroweg.escolajpa.app.dto.professor.ProfessorRequestDto;
import com.weg.centroweg.escolajpa.app.dto.professor.ProfessorResponseDto;
import com.weg.centroweg.escolajpa.app.mapper.professor.ProfessorMapper;
import com.weg.centroweg.escolajpa.domain.entity.Professor;
import com.weg.centroweg.escolajpa.domain.repository.ProfessorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class ProfessorService {

    private final ProfessorRepository repository;
    private final ProfessorMapper mapper;


    public ProfessorResponseDto save (ProfessorRequestDto request){
        Professor professor = mapper.toEntity(request);

        repository.save(professor);

        return mapper.toDto(professor);
    }

    public ProfessorResponseDto findById (Long id){
        Professor professor = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Professor não encontrado"));

        return mapper.toDto(professor);
    }

    public List<ProfessorResponseDto> findAll(){

        return repository.findAll()
                .stream()
                .map(mapper::toDto)
                .toList();
    }

    public ProfessorResponseDto update (Long id, ProfessorRequestDto request){
        Professor professor = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Professor não encontrado"));

        professor.setNome(request.nome());
        professor.setEspecialidade(request.especialidade());
        repository.save(professor);

        return mapper.toDto(professor);
    }

    public void delete (Long id) {
        Professor professor = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Professor não encontrado"));

        repository.delete(professor);
    }
}
