package br.com.victor.controle_entregas.controller;

import br.com.victor.controle_entregas.model.Despesa;
import br.com.victor.controle_entregas.repository.DespesaRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import br.com.victor.controle_entregas.exception.RecursoNaoEncontradoException;

import java.util.List;

@RestController
@RequestMapping("/despesas")
public class DespesaController {

    private final DespesaRepository despesaRepository;

    public DespesaController(DespesaRepository despesaRepository) {
        this.despesaRepository = despesaRepository;
    }

    @GetMapping
    public List<Despesa> listarTodas() {
        return despesaRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Despesa> buscarPorId(@PathVariable Long id) {
        return despesaRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Despesa com id " + id + " não encontrada."));
    }

    @PostMapping
    public ResponseEntity<Despesa> cadastrar(@Valid @RequestBody Despesa despesa) {
        Despesa salva = despesaRepository.save(despesa);
        return ResponseEntity.status(HttpStatus.CREATED).body(salva);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Despesa> atualizar(@PathVariable Long id, @Valid @RequestBody Despesa dados) {
        return despesaRepository.findById(id)
                .map(despesa -> {
                    despesa.setDataDespesa(dados.getDataDespesa());
                    despesa.setTipo(dados.getTipo());
                    despesa.setValor(dados.getValor());
                    despesa.setDescricao(dados.getDescricao());
                    return ResponseEntity.ok(despesaRepository.save(despesa));
                })
                .orElseThrow(() -> new RecursoNaoEncontradoException("Despesa com id " + id + " não encontrada."));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        if (!despesaRepository.existsById(id)) {
            throw new RecursoNaoEncontradoException("Despesa com id " + id + " não encontrada.");
        }
        despesaRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}