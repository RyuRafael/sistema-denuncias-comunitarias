package com.sistema.denuncias.domain.usecases.usuario;

public class FazerLoginInput {
    public String email;
    public String senha;

    public FazerLoginInput(String email, String senha) {
        this.email = email;
        this.senha = senha;
    }
}
