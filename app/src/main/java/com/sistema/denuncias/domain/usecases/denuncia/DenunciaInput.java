package com.sistema.denuncias.domain.usecases.denuncia;

import com.sistema.denuncias.domain.enums.NivelUrgencia;
import com.sistema.denuncias.domain.enums.TipoOcorrencia;

import java.time.LocalDateTime;


public class DenunciaInput {

    public TipoOcorrencia tipoOcorrencia;
    public NivelUrgencia nivelUrgencia;
    public String descricao;
    public byte[] imagem;
    public Double latitude;
    public Double longitude;
    public LocalDateTime dataHora;

    public DenunciaInput(TipoOcorrencia tipoOcorrencia, NivelUrgencia nivelUrgencia, String descricao, LocalDateTime dataHora, double latitue, double longitude, byte[] imagem) {
        this.tipoOcorrencia = tipoOcorrencia;
        this.nivelUrgencia = nivelUrgencia;
        this.descricao = descricao;
        this.dataHora = dataHora;
        this.latitude = latitue;
        this.longitude = longitude;
        this.imagem = imagem;
    }
}
