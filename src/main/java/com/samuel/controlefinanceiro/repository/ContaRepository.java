package com.samuel.controlefinanceiro.repository;

import com.samuel.controlefinanceiro.model.Conta;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContaRepository extends JpaRepository<Conta, Long> {
}