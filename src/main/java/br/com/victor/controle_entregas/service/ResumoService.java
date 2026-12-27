package br.com.victor.controle_entregas.service;

import br.com.victor.controle_entregas.dto.ResumoFinanceiro;
import br.com.victor.controle_entregas.model.Despesa;
import br.com.victor.controle_entregas.model.Entrega;
import br.com.victor.controle_entregas.repository.DespesaRepository;
import br.com.victor.controle_entregas.repository.EntregaRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ResumoService {

    private final EntregaRepository entregaRepository;
    private final DespesaRepository despesaRepository;

    public ResumoService(EntregaRepository entregaRepository, DespesaRepository despesaRepository) {
        this.entregaRepository = entregaRepository;
        this.despesaRepository = despesaRepository;
    }

    public ResumoFinanceiro calcularResumo(LocalDate inicio, LocalDate fim) {
        LocalDateTime inicioDia = inicio.atStartOfDay();
        LocalDateTime fimDia = fim.atTime(23, 59, 59, 999_999_000);

        List<Entrega> entregas = entregaRepository.findByDataHoraBetween(inicioDia, fimDia);
        List<Despesa> despesas = despesaRepository.findByDataDespesaBetween(inicio, fim);

        BigDecimal faturamentoBruto = entregas.stream()
                .map(Entrega::getValorGanho)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal totalKm = entregas.stream()
                .map(Entrega::getDistanciaKm)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal totalDespesas = despesas.stream()
                .map(Despesa::getValor)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal lucroLiquido = faturamentoBruto.subtract(totalDespesas);

        BigDecimal ganhoBrutoPorKm = totalKm.compareTo(BigDecimal.ZERO) > 0
                ? faturamentoBruto.divide(totalKm, 2, RoundingMode.HALF_UP)
                : BigDecimal.ZERO;

        BigDecimal lucroLiquidoPorKm = totalKm.compareTo(BigDecimal.ZERO) > 0
                ? lucroLiquido.divide(totalKm, 2, RoundingMode.HALF_UP)
                : BigDecimal.ZERO;

        return new ResumoFinanceiro(
                inicio,
                fim,
                entregas.size(),
                faturamentoBruto,
                totalDespesas,
                lucroLiquido,
                totalKm,
                ganhoBrutoPorKm,
                lucroLiquidoPorKm
        );
    }
}