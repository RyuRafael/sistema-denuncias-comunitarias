package com.sistema.denuncias.domain.usecases.admin;

import android.os.Build;

import androidx.annotation.RequiresApi;

import com.sistema.denuncias.domain.entities.Alerta;
import com.sistema.denuncias.domain.entities.Denuncia;
import com.sistema.denuncias.domain.repository.AlertaRepository;
import com.sistema.denuncias.domain.repository.UsuarioRepository;

import java.time.LocalDateTime;

public class PublicarAlertaUseCase {

    private final AlertaRepository alertaRepository;


    public PublicarAlertaUseCase(AlertaRepository alertaRepository) {
        this.alertaRepository = alertaRepository;
    }

    public AdminOutPut publicarAlerta(AdminInput input){

        // Criar um novo alerta
        Alerta alerta = new Alerta(input.tituloAlerta, input.descricaoAlerta, input.nivelPerigo, LocalDateTime.now());

        // Salvar alerta
        Alerta salvar = alertaRepository.salvar(alerta);

        return new AdminOutPut(salvar.getId(), salvar.getTitulo(), salvar.getDescricao(), salvar.getNivelPerigo());
    }
}
