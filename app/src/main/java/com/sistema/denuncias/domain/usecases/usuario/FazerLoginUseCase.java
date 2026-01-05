package com.sistema.denuncias.domain.usecases.usuario;

import com.sistema.denuncias.application.auth.AuthSession;
import com.sistema.denuncias.domain.entities.Usuario;
import com.sistema.denuncias.domain.repository.UsuarioRepository;

public class FazerLoginUseCase {

    private final UsuarioRepository usuarioRepository;
    private final AuthSession authSession;

    public FazerLoginUseCase(UsuarioRepository usuarioRepository, AuthSession authSession) {
        this.usuarioRepository = usuarioRepository;
        this.authSession = authSession;
    }

    public FazerLoginOutPut autenticar(FazerLoginInput input){
        Usuario usuario = usuarioRepository.buscarEmail(input.email);

        if(usuario == null){
            throw new RuntimeException("E-mail não cadastrado");
        }
        if(!usuario.getSenha().equals(input.senha)){
            throw new RuntimeException("Senha incorreta");
        }

        authSession.iniciarSessao(usuario.getId(), usuario.getTipo());

        return new FazerLoginOutPut(usuario.getId(), usuario.getNome(), usuario.getTipo());
    }
}
