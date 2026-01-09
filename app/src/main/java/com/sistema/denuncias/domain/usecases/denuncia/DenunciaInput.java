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

    public DenunciaInput(TipoOcorrencia tipoOcorrencia, NivelUrgencia nivelUrgencia, String descricao, LocalDateTime dataHora, double latitue, double latitue1, byte[] imagem) {
    }
}
