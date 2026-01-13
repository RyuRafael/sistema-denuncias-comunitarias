package com.sistema.denuncias.domain.entities;

import android.os.Build;

import androidx.annotation.RequiresApi;

import com.sistema.denuncias.domain.enums.NivelUrgencia;
import com.sistema.denuncias.domain.enums.StatusDenuncia;
import com.sistema.denuncias.domain.enums.TipoOcorrencia;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class Denuncia {
    private Long id;
    private TipoOcorrencia tipoOcorrencia;
    private String descricao;
    private StatusDenuncia status;
    private NivelUrgencia nivelUrgencia;
    private boolean vericidade;
    private Usuario usuario;
    private Localizacao localizacao;
    private Imagem imagem;
    private String dataHora;

    @RequiresApi(api = Build.VERSION_CODES.O)
    public Denuncia(TipoOcorrencia tipoOcorrencia, NivelUrgencia nivelUrgencia, String descricao, Usuario usuario){

        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        LocalDateTime dataHora = LocalDateTime.now();

        if(validarDescricao(descricao)){
            throw new RuntimeException("Descrição obrigatória");
        }
        if(validarTipo(tipoOcorrencia)){
            throw new RuntimeException("Tipo de ocorrência é obrigatório");
        }
        if (validarNivel(nivelUrgencia)){
            throw new RuntimeException("Nível de urgência é obrigatórios");
        }
        if (usuario == null) {
            throw new RuntimeException("Usuário obrigatório");
        }

        this.tipoOcorrencia = tipoOcorrencia;
        this.nivelUrgencia = nivelUrgencia;
        this.descricao = descricao;
        this.usuario = usuario;
        this.status = StatusDenuncia.PENDENTE;
        this.dataHora = dataHora.format(dtf);
    }


    public Denuncia() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public TipoOcorrencia getTipoOcorrencia() {
        return tipoOcorrencia;
    }

    public void setTipoOcorrencia(TipoOcorrencia tipoOcorrencia) {
        this.tipoOcorrencia = tipoOcorrencia;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public StatusDenuncia getStatus() {
        return status;
    }

    public void setStatus(StatusDenuncia status) {
        this.status = status;
    }

    public NivelUrgencia getNivelUrgencia() {
        return nivelUrgencia;
    }

    public void setNivelUrgencia(NivelUrgencia nivelUrgencia) {
        this.nivelUrgencia = nivelUrgencia;
    }

    public boolean isVericidade() {
        return vericidade;
    }

    public void setVericidade(boolean vericidade) {
        this.vericidade = vericidade;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Localizacao getLocalizacao() {
        return localizacao;
    }

    public void setLocalizacao(Localizacao localizacao) {
        this.localizacao = localizacao;
    }

    public Imagem getImagem() {
        return imagem;
    }

    public void setImagem(Imagem imagem) {
        this.imagem = imagem;
    }

    public String getDataHora() {
        return dataHora;
    }

    public void setDataHora(String dataHora) {
        this.dataHora = dataHora;
    }

    // Anexar imagem
    public void anexarImagem(Imagem imagem){
        if (imagem == null) {
            throw new RuntimeException("Imagem inválida");
        }
        this.imagem = imagem;
    }

    // Anexar localização
    public void definirLocalizacao(Localizacao localizacao){
        if (localizacao == null) {
            throw new RuntimeException("Localização inválida");
        }
        this.localizacao = localizacao;
    }

    // Alterar status da denúncia
    public void alterarStatus(StatusDenuncia novoStatus) {

        if (this.status == StatusDenuncia.CONCLUIDO) {
            throw new RuntimeException("Denúncia já concluída");
        }
        if (novoStatus != StatusDenuncia.CONCLUIDO) {
            throw new RuntimeException("Status inválido");
        }

        this.status = novoStatus;
    }

    private boolean validarDescricao(String descricao){
            return descricao == null || descricao.isEmpty();
    }
    // Validar tipo de ocorrência
    private  boolean validarTipo(TipoOcorrencia tipoOcorrencia){
            return tipoOcorrencia == null;
    }
    // Validar tipo de ocorrência
    private  boolean validarNivel(NivelUrgencia nivelUrgencia){
            return nivelUrgencia == null;
    }
}
