package com.sistema.denuncias.domain.usecases.admin;

import com.sistema.denuncias.domain.entities.Alerta;
import com.sistema.denuncias.domain.repository.AlertaRepository;

public class ListarAlertasUseCase {

    private final AlertaRepository alertaRepository;


    public ListarAlertasUseCase(AlertaRepository alertaRepository) {
        this.alertaRepository = alertaRepository;
    }

    public AdminOutPut listarAlerta(){
      return new AdminOutPut(alertaRepository.listaAlarte());
    }
}
