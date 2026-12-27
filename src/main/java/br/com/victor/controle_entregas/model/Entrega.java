package br.com.victor.controle_entregas.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "entregas")
public class Entrega {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "A data e hora são obrigatórias")
    @Column(name = "data_hora", nullable = false)
    private LocalDateTime dataHora;

    @Column(nullable = false, length = 50)
    private String plataforma = "99 Food";

    @NotNull(message = "O valor ganho é obrigatório")
    @Positive(message = "O valor ganho deve ser maior que zero")
    @Column(name = "valor_ganho", nullable = false, precision = 10, scale = 2)
    private BigDecimal valorGanho;

    @NotNull(message = "A distância é obrigatória")
    @Positive(message = "A distância deve ser maior que zero")
    @Column(name = "distancia_km", nullable = false, precision = 6, scale = 2)
    private BigDecimal distanciaKm;

    @Column(length = 150)
    private String observacao;

    public Entrega() {
    }

    public Entrega(LocalDateTime dataHora, String plataforma, BigDecimal valorGanho, BigDecimal distanciaKm, String observacao) {
        this.dataHora = dataHora;
        this.plataforma = (plataforma == null || plataforma.isBlank()) ? "99 Food" : plataforma;
        this.valorGanho = valorGanho;
        this.distanciaKm = distanciaKm;
        this.observacao = observacao;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDateTime getDataHora() { return dataHora; }
    public void setDataHora(LocalDateTime dataHora) { this.dataHora = dataHora; }

    public String getPlataforma() { return plataforma; }
    public void setPlataforma(String plataforma) { this.plataforma = plataforma; }

    public BigDecimal getValorGanho() { return valorGanho; }
    public void setValorGanho(BigDecimal valorGanho) { this.valorGanho = valorGanho; }

    public BigDecimal getDistanciaKm() { return distanciaKm; }
    public void setDistanciaKm(BigDecimal distanciaKm) { this.distanciaKm = distanciaKm; }

    public String getObservacao() { return observacao; }
    public void setObservacao(String observacao) { this.observacao = observacao; }
}