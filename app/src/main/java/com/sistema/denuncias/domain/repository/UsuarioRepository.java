package com.sistema.denuncias.domain.repository;

import com.sistema.denuncias.domain.entities.Usuario;

import java.util.List;

public interface UsuarioRepository {

    public Usuario salvar(Usuario usuario);
    public Usuario buscarEmail(String email);
    public Usuario buscarPorId(Long id);
    public List<Usuario> listaTodosUsuarios();

}
