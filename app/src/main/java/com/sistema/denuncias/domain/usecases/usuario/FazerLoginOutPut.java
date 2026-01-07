package com.sistema.denuncias.domain.usecases.usuario;

import com.sistema.denuncias.domain.enums.TipoUsuario;

public class FazerLoginOutPut {
    public Long idUsuario;
    public String nome;
    public TipoUsuario tipoUsuario;

    public FazerLoginOutPut(Long idUsuario, String nome, TipoUsuario tipoUsuario) {
        this.idUsuario = idUsuario;
        this.nome = nome;
        this.tipoUsuario = tipoUsuario;
    }

    public Long getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public TipoUsuario getTipoUsuario() {
        return tipoUsuario;
    }

    public void setTipoUsuario(TipoUsuario tipoUsuario) {
        this.tipoUsuario = tipoUsuario;
    }
}
