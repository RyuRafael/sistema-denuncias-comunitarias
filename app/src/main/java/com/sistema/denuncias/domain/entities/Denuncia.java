package com.sistema.denuncias.domain.entities;

import com.sistema.denuncias.domain.enums.NivelUrgencia;
import com.sistema.denuncias.domain.enums.StatusDenuncia;
import com.sistema.denuncias.domain.enums.TipoOcorrencia;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Denuncia {
    private Long id;
    private TipoOcorrencia tipoOcorrencia;
    private String descricao;
    private StatusDenuncia status;
    private NivelUrgencia nivelUrgencia;
    private LocalDateTime dataHora;
    private Usuario usuario;
    private Localizacao localizacao;

    List<Imagem> imagens = new ArrayList<>();

    public Denuncia(TipoOcorrencia tipoOcorrencia, NivelUrgencia nivelUrgencia, String descricao, Usuario usuario){
        this.tipoOcorrencia = tipoOcorrencia;
        this.status = status;
        this.nivelUrgencia = nivelUrgencia;
        this.usuario = usuario;

    }

    public Long getId() {
        return id;
    }

    public String getDescricao() {
        return descricao;
    }

    public StatusDenuncia getStatus() {
        return status;
    }

    public void setLocalizacao(Localizacao localizacao) {
        this.localizacao = localizacao;
    }

    public void setImagens(List<Imagem> imagens) {
        this.imagens = imagens;
    }

    public void setStatus(StatusDenuncia status) {
        this.status = status;
    }
}
