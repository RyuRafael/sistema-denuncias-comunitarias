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
}
