package com.sistema.denuncias.application.auth;

import com.sistema.denuncias.domain.enums.TipoUsuario;

public interface AuthSession {

    public void iniciarSessao(Long id, TipoUsuario tipoUsuario);
    public void encerrarSessao();
    public boolean isAutenticado();
    public Long getUsuarioId();
    public TipoUsuario geTipoUsuario();
    public boolean isAdmin();
}
