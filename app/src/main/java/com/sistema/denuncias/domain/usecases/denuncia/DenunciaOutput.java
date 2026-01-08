package com.sistema.denuncias.domain.usecases.denuncia;

import android.os.Build;

import androidx.annotation.RequiresApi;

import com.sistema.denuncias.domain.enums.NivelUrgencia;
import com.sistema.denuncias.domain.enums.StatusDenuncia;
import com.sistema.denuncias.domain.enums.TipoOcorrencia;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;




/**
 * DenunciaOutput
 * Usado por:
 * - RegistrarDenunciaUseCase (construtor simples)
 * - BuscarDenunciaPorIdUseCase (construtor completo)
 */

public class DenunciaOutput {

    private Long id;
    private TipoOcorrencia tipoOcorrencia;
    private String descricao;
    private StatusDenuncia status;
    private NivelUrgencia nivelUrgencia;
    private LocalDateTime dataHora;

    private byte[] imagem;
    private Double latitude;
    private Double longitude;


    // CONSTRUTOR – REGISTRAR
    public DenunciaOutput(Long id, StatusDenuncia status, String descricao, LocalDateTime dataHora) {
        this.id = id;
        this.status = status;
        this.descricao = descricao;
        this.dataHora = dataHora;
    }

    // CONSTRUTOR – BUSCAR POR ID
    public DenunciaOutput(
            TipoOcorrencia tipoOcorrencia, String descricao,
            StatusDenuncia status, NivelUrgencia nivelUrgencia,
            LocalDateTime dataHora, byte[] imagem,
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

    public Long getId() {
        return id;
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


    @RequiresApi(api = Build.VERSION_CODES.O)
    public String getDataFormatada(){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        return dataHora.format(formatter);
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
