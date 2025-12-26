package com.sistema.denuncias.domain.usecases.admin;

public class BloquearUsuarioOutPut {
    private Long id;
    private boolean bloqueado;

    public BloquearUsuarioOutPut(Long id, boolean bloqueado) {
        this.id = id;
        this.bloqueado = bloqueado;
    }
}
