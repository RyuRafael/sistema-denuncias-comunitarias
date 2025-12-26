package com.sistema.denuncias.domain.usecases.usuario;

import com.sistema.denuncias.domain.entities.Usuario;
import com.sistema.denuncias.domain.repository.UsuarioRepository;

public class FazerLoginUseCase {

    private final UsuarioRepository usuarioRepository;

    public FazerLoginUseCase(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public FazerLoginOutPut autenticar(FazerLoginInput input){
        Usuario usuario = usuarioRepository.buscarEmail(input.email);

        if(usuario == null){
            throw new RuntimeException("E-mail não cadastrado");
        }
        if(!usuario.getSenha().equals(input.senha)){
            throw new RuntimeException("Senha incorreta");
        }


        return new FazerLoginOutPut(usuario.getId(), usuario.getNome(), usuario.getTipo());
    }
}
