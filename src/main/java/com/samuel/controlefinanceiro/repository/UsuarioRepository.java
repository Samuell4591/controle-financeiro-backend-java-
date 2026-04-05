package com.samuel.controlefinanceiro.repository;

import com.samuel.controlefinanceiro.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
}
