package com.samuel.controlefinanceiro.controller;

import com.samuel.controlefinanceiro.model.Conta;
import com.samuel.controlefinanceiro.service.ContaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/contas")
public class ContaController {

    private final ContaService contaService;

    public ContaController(ContaService contaService) {
        this.contaService = contaService;
    }

    @GetMapping
    public List<Conta> listarTodos() {
        return contaService.listarTodos();
    }

    @GetMapping("/{id}")
    public Optional<Conta> buscarPorId(@PathVariable Long id) {
        return contaService.buscarPorId(id);
    }

    @PostMapping
    public Conta salvar(@RequestBody Conta conta) {
        return contaService.salvar(conta);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        contaService.deletar(id);
    }
}