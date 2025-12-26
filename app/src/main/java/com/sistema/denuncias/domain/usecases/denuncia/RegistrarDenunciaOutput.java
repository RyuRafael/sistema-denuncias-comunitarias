package com.sistema.denuncias.domain.usecases.denuncia;

import com.sistema.denuncias.domain.enums.StatusDenuncia;

public class RegistrarDenunciaOutput {

    public Long denunciaId;
    public StatusDenuncia status;
    public String mensagem;

    public RegistrarDenunciaOutput(Long denunciaId, StatusDenuncia status, String mensagem) {
        this.denunciaId = denunciaId;
        this.status = status;
        this.mensagem = mensagem;
    }
}
