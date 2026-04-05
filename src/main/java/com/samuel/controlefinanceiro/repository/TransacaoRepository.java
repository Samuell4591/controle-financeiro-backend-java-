package com.samuel.controlefinanceiro.repository;

import com.samuel.controlefinanceiro.model.Transacao;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransacaoRepository extends JpaRepository<Transacao, Long> {
}