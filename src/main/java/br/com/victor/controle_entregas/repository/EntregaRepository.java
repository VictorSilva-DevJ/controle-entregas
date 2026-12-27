package br.com.victor.controle_entregas.repository;

import br.com.victor.controle_entregas.model.Entrega;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface EntregaRepository extends JpaRepository<Entrega, Long> {
    List<Entrega> findByDataHoraBetween(LocalDateTime inicio, LocalDateTime fim);
}