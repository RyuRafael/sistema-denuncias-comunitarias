package com.sistema.denuncias.domain.usecases.admin;

import com.sistema.denuncias.domain.repository.AlertaRepository;

public class ExcluirAlertaUseCase {

    private final AlertaRepository alertaRepository;

    public ExcluirAlertaUseCase(AlertaRepository alertaRepository) {
        this.alertaRepository = alertaRepository;
    }

    public void excluirAlerta(Long idAlerta) {
        alertaRepository.excluirAlerta(idAlerta);
    }
}
