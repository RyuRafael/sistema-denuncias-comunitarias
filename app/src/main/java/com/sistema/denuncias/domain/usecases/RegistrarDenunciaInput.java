package com.sistema.denuncias.domain.usecases;

import com.sistema.denuncias.domain.entities.Localizacao;
import com.sistema.denuncias.domain.enums.NivelUrgencia;
import com.sistema.denuncias.domain.enums.TipoOcorrencia;

import java.util.List;

public class RegistrarDenunciaInput {

    public long usuarioId;
    public TipoOcorrencia tipoOcorrencia;
    public NivelUrgencia nivelUrgencia;
    public String descricao;
    public String imagem;
    public Localizacao localizacao;

}
