package com.sistema.denuncias.application.auth;

import com.sistema.denuncias.domain.enums.TipoUsuario;

public class AuthSessionImpl implements AuthSession {

    private Long idUsuario;
    private TipoUsuario tipoUsuario;

    @Override
    public void iniciarSessao(Long id, TipoUsuario tipoUsuario) {
        this.idUsuario = id;
        this.tipoUsuario = tipoUsuario;

    }

    @Override
    public void encerrarSessao() {
        this.idUsuario = null;
        this.tipoUsuario = null;

    }

    @Override
    public boolean isAutenticado() {
        return idUsuario != null;
    }

    @Override
    public Long getUsuarioId() {
        return idUsuario;
    }

    @Override
    public TipoUsuario geTipoUsuario() {
        return tipoUsuario;
    }

    @Override
    public boolean isAdmin() {
        return tipoUsuario == TipoUsuario.ADMIN;
    }
}
