package com.weg.centroweg.escolajpa.domain.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

@Entity
public class Matricula {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long alunoId;

    @Column(nullable = false)
    private Long turmaId;

    public Matricula(Long alunoId, Long turmaId) {
        this.alunoId = alunoId;
        this.turmaId = turmaId;
    }
}
