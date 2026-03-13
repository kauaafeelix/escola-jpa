package com.weg.centroweg.escolajpa.domain.repository;

import com.weg.centroweg.escolajpa.domain.entity.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlunoRepository extends JpaRepository<Aluno, Long> {
}
