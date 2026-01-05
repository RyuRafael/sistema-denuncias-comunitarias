package com.sistema.denuncias.domain.usecases.admin;

import com.sistema.denuncias.domain.entities.Alerta;
import com.sistema.denuncias.domain.repository.AlertaRepository;

import java.util.List;

public class ListarAlertasUseCase {

    private final AlertaRepository alertaRepository;

    public ListarAlertasUseCase(AlertaRepository alertaRepository) {
        this.alertaRepository = alertaRepository;
    }

    public List<Alerta> listarAlerta(){
      return alertaRepository.listaAlarte();
    }
}
