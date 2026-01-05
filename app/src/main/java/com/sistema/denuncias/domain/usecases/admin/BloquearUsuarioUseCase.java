package com.sistema.denuncias.domain.usecases.admin;

import com.sistema.denuncias.application.auth.AuthSession;
import com.sistema.denuncias.domain.entities.Usuario;
import com.sistema.denuncias.domain.repository.DenunciaRepository;
import com.sistema.denuncias.domain.repository.UsuarioRepository;

public class BloquearUsuarioUseCase {

    private final UsuarioRepository usuarioRepository;
    private final DenunciaRepository denunciaRepository;
    private final AuthSession authSession;

    public BloquearUsuarioUseCase(UsuarioRepository usuarioRepository, DenunciaRepository denunciaRepository, AuthSession authSession) {
        this.usuarioRepository = usuarioRepository;
        this.denunciaRepository = denunciaRepository;
        this.authSession = authSession;
    }

    public void bloquearUsuario(Long idUsuario){

        if(!authSession.isAutenticado()){
            throw new RuntimeException("Usuário não autenticado");
        }
        if(!authSession.isAdmin()){
            throw new RuntimeException("Usuário não autorizado");
        }

        Usuario usuario = usuarioRepository.buscarPorId(idUsuario);

        if(usuario == null){
            throw new RuntimeException("Usuário não encontrado");
        }
        int totalDenunciasFalsas = denunciaRepository.denunciasFalsas(idUsuario);

        usuario.validarBloqueio(totalDenunciasFalsas);

        usuarioRepository.salvar(usuario);
    }
}
