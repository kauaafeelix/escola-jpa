package com.weg.centroweg.escolajpa.infra.controller.aluno;

import com.weg.centroweg.escolajpa.app.dto.aluno.AlunoRequestDto;
import com.weg.centroweg.escolajpa.app.dto.aluno.AlunoResponseDto;
import com.weg.centroweg.escolajpa.app.service.AlunoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/alunos")
public class AlunoController {

    private final AlunoService alunoService;

    @PostMapping
    public AlunoResponseDto save(
            @Valid @RequestBody AlunoRequestDto request
    ){
        return alunoService.save(request);
    }

    @GetMapping
    public List<AlunoResponseDto> findAll(){
        return alunoService.findAll();
    }

    @GetMapping("/{id}")
    public AlunoResponseDto findById(
            @PathVariable Long id
    ){
        return alunoService.findById(id);
    }

    @PutMapping ("/{id}")
    public AlunoResponseDto update(
            @PathVariable Long id,
            @Valid @RequestBody AlunoRequestDto request
    ) {

        return alunoService.update(id, request);

    }

        @DeleteMapping("/{id}")
    public void delete(
            @PathVariable Long id
    ){

        alunoService.delete(id);

    }


}
