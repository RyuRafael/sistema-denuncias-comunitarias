package com.sistema.denuncias.domain.usecases.usuario;

public class CriarContaInput {

    public String nome;
    public String email;
    public String senha;
    public String cep;

    public CriarContaInput(String nome, String email, String senha, String cep) {
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.cep = cep;
    }
}
