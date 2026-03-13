package com.weg.centroweg.escolajpa.infra.controller.curso;

import com.weg.centroweg.escolajpa.app.dto.curso.CursoRequestDto;
import com.weg.centroweg.escolajpa.app.dto.curso.CursoResponseDto;
import com.weg.centroweg.escolajpa.app.service.CursoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/cursos")
public class CursoController {

    private final CursoService cursoService;

    @PostMapping
    public CursoResponseDto save(
            @Valid @RequestBody CursoRequestDto request
    ){
        return cursoService.save(request);
    }

    @GetMapping
    public List<CursoResponseDto> findAll(){
        return cursoService.findAll();
    }

    @GetMapping("/{id}")
    public CursoResponseDto findById(
            @PathVariable Long id
    ){
        return cursoService.findById(id);
    }

    @PutMapping("/{id}")
    public CursoResponseDto update(
            @PathVariable Long id,
            @Valid @RequestBody CursoRequestDto request
    ) {

        return cursoService.update(id, request);

    }

    @DeleteMapping("/{id}")
    public void delete(
            @PathVariable Long id
    ){

        cursoService.delete(id);

    }

}
