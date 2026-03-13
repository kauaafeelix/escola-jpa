package com.weg.centroweg.escolajpa.infra.controller.turma;

import com.weg.centroweg.escolajpa.app.dto.turma.TurmaRequestDto;
import com.weg.centroweg.escolajpa.app.dto.turma.TurmaResponseDto;
import com.weg.centroweg.escolajpa.app.service.TurmaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/turmas")
public class TurmaController {

    private final TurmaService turmaService;

    @PostMapping
    public TurmaResponseDto save(
            @Valid @RequestBody TurmaRequestDto request
    ){
        return turmaService.save(request);
    }

    @GetMapping
    public List<TurmaResponseDto> findAll(){
        return turmaService.findAll();
    }

    @GetMapping("/{id}")
    public TurmaResponseDto findById(
            @PathVariable Long id
    ){
        return turmaService.findById(id);
    }

    @PutMapping ("/{id}")
    public TurmaResponseDto update(
            @PathVariable Long id,
            @Valid @RequestBody TurmaRequestDto request
    ) {

        return turmaService.update(id, request);

    }

    @DeleteMapping("/{id}")
    public void delete(
            @PathVariable Long id
    ){

        turmaService.delete(id);

    }

}
