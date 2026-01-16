package com.sistema.denuncias.domain.repository;

import com.sistema.denuncias.domain.entities.Alerta;

import java.util.List;

public interface AlertaRepository {

    Alerta salvar(Alerta alerta);
    List<Alerta> listaAlerta();

    void excluirAlerta(Long idAlerta);
}
