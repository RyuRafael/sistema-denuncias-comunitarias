package com.sistema.denuncias.domain.usecases.denuncia;

import com.sistema.denuncias.domain.enums.NivelUrgencia;
import com.sistema.denuncias.domain.enums.TipoOcorrencia;


public class DenunciaInput {

    public TipoOcorrencia tipoOcorrencia;
    public NivelUrgencia nivelUrgencia;
    public String descricao;
    public byte[] imagem;

    public Double latitude;
    public Double longitude;

}
