package com.sistema.denuncias.domain.usecases.admin;

import android.os.Build;

import androidx.annotation.RequiresApi;

import com.sistema.denuncias.domain.enums.NivelUrgencia;
import com.sistema.denuncias.domain.enums.StatusDenuncia;
import com.sistema.denuncias.domain.enums.TipoOcorrencia;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class AlterarStatusDenunciaOutPut {
    private TipoOcorrencia tipoOcorrencia;
    private String descricao;
    private StatusDenuncia status;
    private NivelUrgencia nivelUrgencia;
    private String dataHora;

    private byte[] imagem;
    private Double latitude;
    private Double longitude;

    public AlterarStatusDenunciaOutPut(
            TipoOcorrencia tipoOcorrencia, String descricao,
            StatusDenuncia status, NivelUrgencia nivelUrgencia,
            String dataHora, byte[] imagem,
            Double latitude, Double longitude
    ){
        this.tipoOcorrencia = tipoOcorrencia;
        this.descricao = descricao;
        this.status = status;
        this.nivelUrgencia = nivelUrgencia;
        this.dataHora = dataHora;
        this.imagem = imagem;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public TipoOcorrencia getTipoOcorrencia() {
        return tipoOcorrencia;
    }

    public String getDescricao() {
        return descricao;
    }

    public StatusDenuncia getStatus() {
        return status;
    }

    public NivelUrgencia getNivelUrgencia() {
        return nivelUrgencia;
    }
    public String getDataHora() {
        return dataHora;
    }

    public byte[] getImagem() {
        return imagem;
    }

    public Double getLatitude() {
        return latitude;
    }

    public Double getLongitude() {
        return longitude;
    }
}
