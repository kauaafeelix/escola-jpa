package com.weg.centroweg.escolajpa.infra.controller.professor;

import com.weg.centroweg.escolajpa.app.dto.professor.ProfessorRequestDto;
import com.weg.centroweg.escolajpa.app.dto.professor.ProfessorResponseDto;
import com.weg.centroweg.escolajpa.app.service.ProfessorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/professores")
public class ProfessorController {

    private final ProfessorService professorService;

    @PostMapping
    public ProfessorResponseDto save(
            @Valid @RequestBody ProfessorRequestDto request
    ){
        return professorService.save(request);
    }

    @GetMapping
    public List<ProfessorResponseDto> findAll(){
        return professorService.findAll();
    }

    @GetMapping("/{id}")
    public ProfessorResponseDto findById(
            @PathVariable Long id
    ){
        return professorService.findById(id);
    }

    @PutMapping ("/{id}")
    public ProfessorResponseDto update(
            @PathVariable Long id,
            @Valid @RequestBody ProfessorRequestDto request
    ) {

        return professorService.update(id, request);

    }

    @DeleteMapping("/{id}")
    public void delete(
            @PathVariable Long id
    ){

        professorService.delete(id);

    }

}
