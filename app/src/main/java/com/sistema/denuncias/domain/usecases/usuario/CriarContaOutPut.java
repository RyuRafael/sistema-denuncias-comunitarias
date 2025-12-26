package com.sistema.denuncias.domain.usecases.usuario;

public class CriarContaOutPut {

    public Long id;
    public String email;
    public String tipo;
    public boolean bloqueado;

    public CriarContaOutPut(Long id, String email, String tipo, boolean bloqueado) {
        this.id = id;
        this.email = email;
        this.tipo = tipo;
        this.bloqueado = bloqueado;
    }
}
