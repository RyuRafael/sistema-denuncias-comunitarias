package com.sistema.denuncias.data.repository;

import com.sistema.denuncias.domain.entities.Usuario;

public interface UsuarioRepository {
    public Usuario buscarPorId(Long id);
}
