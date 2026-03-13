package com.weg.centroweg.escolajpa.infra.controller.matricula;

import com.weg.centroweg.escolajpa.app.dto.matricula.MatriculaRequestDto;
import com.weg.centroweg.escolajpa.app.dto.matricula.MatriculaResponseDto;
import com.weg.centroweg.escolajpa.app.service.MatriculaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/matriculas")
public class MatriculaController {

    private final MatriculaService matriculaService;

    @PostMapping
    public MatriculaResponseDto save(
            @Valid @RequestBody MatriculaRequestDto request
    ){
        return matriculaService.save(request);
    }

    @GetMapping
    public List<MatriculaResponseDto> findAll(){
        return matriculaService.findAll();
    }

    @GetMapping("/{id}")
    public MatriculaResponseDto findById(
            @PathVariable Long id
    ){
        return matriculaService.findById(id);
    }

    @PutMapping ("/{id}")
    public MatriculaResponseDto update(
            @PathVariable Long id,
            @Valid @RequestBody MatriculaRequestDto request
    ) {

        return matriculaService.update(id, request);

    }

    @DeleteMapping("/{id}")
    public void delete(
            @PathVariable Long id
    ){

        matriculaService.delete(id);

    }

}
