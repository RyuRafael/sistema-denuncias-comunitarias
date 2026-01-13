package com.sistema.denuncias.data.database.entities;


import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

import java.time.LocalDateTime;


@Entity(tableName = "denuncia")
public class DenunciaEntity {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id_denuncia")
    private Long id;

    @ColumnInfo(name = "id_usuario")
    private Long idUsuario;

    @ColumnInfo(name = "id_imagem")
    private Long idImagem;

    @ColumnInfo(name = "id_localizacao")
    private Long idLocalizacao;

    @ColumnInfo(name = "tipo_ocorrencia")
    private String tipoOcorrencia;

    @ColumnInfo(name = "descricao")
    private String descricao;

    @ColumnInfo(name = "status_denuncia")
    private String statusDenuncia;

    @ColumnInfo(name = "nivel_urgencia")
    private String nivelUrgencia;

    @ColumnInfo(name = "vericidade")
    private boolean vericidade;

    @ColumnInfo(name = "data_hora")
    private String dataHora;

    public DenunciaEntity() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }

    public Long getIdImagem() {
        return idImagem;
    }

    public void setIdImagem(Long idImagem) {
        this.idImagem = idImagem;
    }

    public Long getIdLocalizacao() {
        return idLocalizacao;
    }

    public void setIdLocalizacao(Long idLocalizacao) {
        this.idLocalizacao = idLocalizacao;
    }

    public String getTipoOcorrencia() {
        return tipoOcorrencia;
    }

    public void setTipoOcorrencia(String tipoOcorrencia) {
        this.tipoOcorrencia = tipoOcorrencia;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getStatusDenuncia() {
        return statusDenuncia;
    }

    public void setStatusDenuncia(String statusDenuncia) {
        this.statusDenuncia = statusDenuncia;
    }

    public String getNivelUrgencia() {
        return nivelUrgencia;
    }

    public void setNivelUrgencia(String nivelUrgencia) {
        this.nivelUrgencia = nivelUrgencia;
    }

    public boolean isVericidade() {
        return vericidade;
    }

    public void setVericidade(boolean vericidade) {
        this.vericidade = vericidade;
    }

    public String getDataHora() {
        return dataHora;
    }

    public void setDataHora(String dataHora) {
        this.dataHora = dataHora;
    }
}
