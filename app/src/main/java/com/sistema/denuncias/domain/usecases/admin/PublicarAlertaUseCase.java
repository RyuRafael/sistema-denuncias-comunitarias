package com.sistema.denuncias.domain.usecases.admin;

import android.os.Build;

import androidx.annotation.RequiresApi;

import com.sistema.denuncias.application.auth.AuthSession;
import com.sistema.denuncias.domain.entities.Alerta;
import com.sistema.denuncias.domain.entities.Usuario;
import com.sistema.denuncias.domain.repository.AlertaRepository;
import com.sistema.denuncias.domain.repository.UsuarioRepository;

public class PublicarAlertaUseCase {

    private final AlertaRepository alertaRepository;
    private final AuthSession authSession;
    private final UsuarioRepository usuarioRepository;


    public PublicarAlertaUseCase(AlertaRepository alertaRepository, AuthSession authSession, UsuarioRepository usuarioRepository) {
        this.alertaRepository = alertaRepository;
        this.authSession = authSession;
        this.usuarioRepository = usuarioRepository;
    }

    @RequiresApi(api = Build.VERSION_CODES.O)
    public AdminOutPut publicarAlerta(AdminInput input){

        Long idUsuario = authSession.getUsuarioId();

        if(!authSession.isAutenticado()){
            throw new RuntimeException("Usuário não autenticado");
        }

        Usuario usuario = usuarioRepository.buscarPorId(idUsuario);

        if(usuario == null){
            throw new RuntimeException("Usuário não encontrado");
        }

        Alerta alerta = new Alerta(input.tituloAlerta, input.descricaoAlerta, input.nivelPerigo, usuario);

        // Salvar alerta
        Alerta salvar = alertaRepository.salvar(alerta);

        return new AdminOutPut(salvar.getTitulo(), salvar.getDescricao(), salvar.getNivelPerigo(), salvar.getDataHora());
    }
}
