package com.samuel.controlefinanceiro.controller;

import com.samuel.controlefinanceiro.model.Transacao;
import com.samuel.controlefinanceiro.service.TransacaoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/transacoes")
public class TransacaoController {

    private final TransacaoService transacaoService;

    public TransacaoController(TransacaoService transacaoService) {
        this.transacaoService = transacaoService;
    }

    @GetMapping
    public List<Transacao> listarTodos() {
        return transacaoService.listarTodos();
    }

    @GetMapping("/{id}")
    public Optional<Transacao> buscarPorId(@PathVariable Long id) {
        return transacaoService.buscarPorId(id);
    }

    @PostMapping
    public Transacao salvar(@RequestBody Transacao transacao) {
        return transacaoService.salvar(transacao);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        transacaoService.deletar(id);
    }
}