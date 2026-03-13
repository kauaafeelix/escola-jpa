package com.weg.centroweg.escolajpa.domain.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

@Entity
public class Turma {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false)
    private Long cursoId;

    @Column(nullable = false)
    private Long professorId;

    public Turma(String nome, Long cursoId, Long professorId) {
        this.nome = nome;
        this.cursoId = cursoId;
        this.professorId = professorId;
    }
}
