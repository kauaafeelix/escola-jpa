package com.weg.centroweg.escolajpa.domain.repository;

import com.weg.centroweg.escolajpa.domain.entity.Professor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfessorRepository extends JpaRepository<Professor, Long> {
}
