package com.sistema.denuncias.domain.usecases.usuario;

import com.sistema.denuncias.domain.entities.Usuario;
import com.sistema.denuncias.domain.repository.UsuarioRepository;

import java.util.List;

public class ListarUsuariosUseCase {

    private final UsuarioRepository usuarioRepository;

    public ListarUsuariosUseCase(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public List<Usuario> listaDeUsuarios(){
        return usuarioRepository.listaTodosUsuarios();
    }
}
