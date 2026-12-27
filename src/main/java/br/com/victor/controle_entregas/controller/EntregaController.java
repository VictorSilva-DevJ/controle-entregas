package br.com.victor.controle_entregas.controller;

import br.com.victor.controle_entregas.exception.RecursoNaoEncontradoException;
import br.com.victor.controle_entregas.model.Entrega;
import br.com.victor.controle_entregas.repository.EntregaRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/entregas")
public class EntregaController {

    private final EntregaRepository entregaRepository;

    public EntregaController(EntregaRepository entregaRepository) {
        this.entregaRepository = entregaRepository;
    }

    @GetMapping
    public List<Entrega> listarTodas() {
        return entregaRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Entrega> buscarPorId(@PathVariable Long id) {
        return entregaRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Entrega com id " + id + " não encontrada."));
    }

    @PostMapping
    public ResponseEntity<Entrega> cadastrar(@Valid @RequestBody Entrega entrega) {
        if (entrega.getPlataforma() == null || entrega.getPlataforma().isBlank()) {
            entrega.setPlataforma("99 Food");
        }
        Entrega salva = entregaRepository.save(entrega);
        return ResponseEntity.status(HttpStatus.CREATED).body(salva);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Entrega> atualizar(@PathVariable Long id, @Valid @RequestBody Entrega dados) {
        return entregaRepository.findById(id)
                .map(entrega -> {
                    entrega.setDataHora(dados.getDataHora());
                    entrega.setPlataforma((dados.getPlataforma() == null || dados.getPlataforma().isBlank())
                            ? "99 Food" : dados.getPlataforma());
                    entrega.setValorGanho(dados.getValorGanho());
                    entrega.setDistanciaKm(dados.getDistanciaKm());
                    entrega.setObservacao(dados.getObservacao());
                    return ResponseEntity.ok(entregaRepository.save(entrega));
                })
                .orElseThrow(() -> new RecursoNaoEncontradoException("Entrega com id " + id + " não encontrada."));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        if (!entregaRepository.existsById(id)) {
            throw new RecursoNaoEncontradoException("Entrega com id " + id + " não encontrada.");
        }
        entregaRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}