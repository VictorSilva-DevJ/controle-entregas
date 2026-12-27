package br.com.victor.controle_entregas.repository;

import br.com.victor.controle_entregas.model.Despesa;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface DespesaRepository extends JpaRepository<Despesa, Long> {
    List<Despesa> findByDataDespesaBetween(LocalDate inicio, LocalDate fim);
}