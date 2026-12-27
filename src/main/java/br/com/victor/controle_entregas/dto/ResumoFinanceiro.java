package br.com.victor.controle_entregas.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record ResumoFinanceiro(
        LocalDate inicio,
        LocalDate fim,
        int totalCorridas,
        BigDecimal faturamentoBruto,
        BigDecimal totalDespesas,
        BigDecimal lucroLiquido,
        BigDecimal totalKm,
        BigDecimal ganhoBrutoPorKm,
        BigDecimal lucroLiquidoPorKm
) {
}