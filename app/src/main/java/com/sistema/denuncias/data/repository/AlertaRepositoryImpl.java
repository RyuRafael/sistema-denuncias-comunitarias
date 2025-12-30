package com.sistema.denuncias.data.repository;

import com.sistema.denuncias.domain.entities.Alerta;
import com.sistema.denuncias.domain.repository.AlertaRepository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class AlertaRepositoryImpl implements AlertaRepository {

    // TODO: Implementação temporaria usando lista como memória
    List<Alerta> alertas = new ArrayList<>();

    @Override
    public Alerta salvar(Alerta alerta) {
        if(alerta.getId() == null){
            alerta.setId((long)(alertas.size() + 1));
        }
        alertas.add(alerta);
        return alerta;
    }
    @Override
    public List<Alerta> listaAlarte() {
        return alertas;
    }
}
