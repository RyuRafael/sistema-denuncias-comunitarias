package com.sistema.denuncias.domain.entities;

import android.os.Build;

import androidx.annotation.RequiresApi;

import com.sistema.denuncias.domain.enums.NivelPerigo;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Alerta {
    private Long id;
    private String titulo;
    private String descricao;
    private NivelPerigo nivelPerigo;
    private String dataHora;

    private Usuario usuario;

    @RequiresApi(api = Build.VERSION_CODES.O)
    public Alerta(String titulo, String descricao, NivelPerigo nivelPerigo, Usuario usuario) {

        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        LocalDateTime dataHora = LocalDateTime.now();

        if(validarTitulo(titulo)){
           throw new RuntimeException("Titulo é obrigatório");
        }
        if (validarDescricao(descricao)){
            throw new RuntimeException("Descrição é obrigatória");
        }
        if (validarNivel(nivelPerigo)){
            throw new RuntimeException("Nível de perigo é obrigatório");
        }

        this.titulo = titulo;
        this.descricao = descricao;
        this.nivelPerigo = nivelPerigo;
        this.dataHora = dataHora.format(dtf);
        this.usuario = usuario;
    }

    public Alerta() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public NivelPerigo getNivelPerigo() {
        return nivelPerigo;
    }

    public void setNivelPerigo(NivelPerigo nivelPerigo) {
        this.nivelPerigo = nivelPerigo;
    }

    public String getDataHora() {
        return dataHora;
    }

    public void setDataHora(String dataHora) {
        this.dataHora = dataHora;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    // Validar informações
    private boolean validarTitulo(String titulo){
        return titulo == null || titulo.isEmpty();
    }
    private boolean validarDescricao(String descricao){
        return descricao == null || descricao.isEmpty();
    }
    private boolean validarNivel(NivelPerigo nivelPerigo){
        return nivelPerigo == null;
    }

}
