package com.sistema.denuncias.data.database.entities;


import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "denuncia")
public class DenunciaEntity {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id_denuncia")
    private Long id;

    @ColumnInfo(name = "id_usuario")
    private Long idUsuario;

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
        statusDenuncia = statusDenuncia;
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
