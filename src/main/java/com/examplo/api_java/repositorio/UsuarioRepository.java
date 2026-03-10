package com.examplo.api_java.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import com.examplo.api_java.model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
}
