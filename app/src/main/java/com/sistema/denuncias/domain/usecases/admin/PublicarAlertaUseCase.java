package com.sistema.denuncias.domain.usecases.admin;

import android.os.Build;

import androidx.annotation.RequiresApi;

import com.sistema.denuncias.application.auth.AuthSession;
import com.sistema.denuncias.domain.entities.Alerta;
import com.sistema.denuncias.domain.repository.AlertaRepository;


import java.time.LocalDateTime;

public class PublicarAlertaUseCase {

    private final AlertaRepository alertaRepository;
    private final AuthSession authSession;

    public PublicarAlertaUseCase(AlertaRepository alertaRepository, AuthSession authSession) {
        this.alertaRepository = alertaRepository;
        this.authSession = authSession;
    }

    @RequiresApi(api = Build.VERSION_CODES.O)
    public AdminOutPut publicarAlerta(AdminInput input){

        if(!authSession.isAutenticado()){
            throw new RuntimeException("Usuário não autenticado");
        }
        if(!authSession.isAdmin()){
            throw new RuntimeException("Usuário não autorizado");
        }

        Alerta alerta = new Alerta(input.tituloAlerta, input.descricaoAlerta, input.nivelPerigo);

        // Salvar alerta
        Alerta salvar = alertaRepository.salvar(alerta);

        return new AdminOutPut(salvar.getTitulo(), salvar.getDescricao(), salvar.getNivelPerigo(), salvar.getDataHora());
    }
}
