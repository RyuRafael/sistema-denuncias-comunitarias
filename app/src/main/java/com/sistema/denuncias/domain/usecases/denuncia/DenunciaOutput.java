package com.sistema.denuncias.domain.usecases.denuncia;

import com.sistema.denuncias.domain.entities.Denuncia;
import com.sistema.denuncias.domain.enums.StatusDenuncia;

import java.util.ArrayList;
import java.util.List;

public class DenunciaOutput {

    // Atributos Registra denúncia
    public Long denunciaId;
    public StatusDenuncia status;
    public String descricao;

    // Atributos buscar Denuncia
    List<Denuncia> denuncias = new ArrayList<>();

    public DenunciaOutput(Long denunciaId, StatusDenuncia status, String descricao) {
        this.denunciaId = denunciaId;
        this.status = status;
        this.descricao = descricao;
    }

    public DenunciaOutput(List<Denuncia> denuncias) {
        this.denuncias = denuncias;
    }
}
