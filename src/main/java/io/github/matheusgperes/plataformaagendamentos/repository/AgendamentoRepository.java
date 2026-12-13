package io.github.matheusgperes.plataformaagendamentos.repository;

import io.github.matheusgperes.plataformaagendamentos.model.Agendamento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AgendamentoRepository extends JpaRepository<Agendamento, Long> {
}