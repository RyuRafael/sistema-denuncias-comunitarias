package com.sistema.denuncias.domain.repository;

import com.sistema.denuncias.domain.entities.Usuario;

public interface UsuarioRepository {

    public Usuario salvar(Usuario usuario);
    public Usuario buscarEmail(String email);
    public Usuario buscarPorId(Long id);

}
