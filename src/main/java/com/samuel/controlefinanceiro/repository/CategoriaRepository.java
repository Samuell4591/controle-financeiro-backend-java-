package com.samuel.controlefinanceiro.repository;

import com.samuel.controlefinanceiro.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}