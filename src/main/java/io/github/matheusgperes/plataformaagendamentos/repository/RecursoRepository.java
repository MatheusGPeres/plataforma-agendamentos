package io.github.matheusgperes.plataformaagendamentos.repository;

import io.github.matheusgperes.plataformaagendamentos.model.Recurso;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RecursoRepository extends JpaRepository<Recurso, Long> {
}