package com.sistema.denuncias.domain.entities;

import com.sistema.denuncias.domain.enums.TipoUsuario;

public class Usuario {

    private Long id;
    private String nome;
    private String email;
    private String senha;
    private String cep;
    private boolean bloqueado;
    private TipoUsuario tipo;

    public Usuario(String nome, String email, String senha, String cep) {

        if(!validaEmail(email)){
            throw new RuntimeException("E-mail inválido");
        }
        if(!validaSenha(senha)){
            throw new RuntimeException("Senha inválido");
        }

        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.cep = cep;
    }

    public Usuario(Long id, String nome, String email, String senha, String cep, boolean bloqueado) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.cep = cep;
        this.bloqueado = bloqueado;
    }

    public Usuario() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public void setBloqueado(boolean bloqueado) {
        this.bloqueado = bloqueado;
    }

    public TipoUsuario getTipo() {
        return tipo;
    }

    public void setTipo(TipoUsuario tipo) {
        this.tipo = tipo;
    }
    // Verificar se o usuário esta ativo
    public boolean isBloqueado(){
        if(bloqueado == true){
            return true;
        }
        return false;
   }

   // Regra para bloquear usuário
    public void
    validarBloqueio(int quantDenunciasFalsas){
        if(quantDenunciasFalsas > 3){
            this.bloqueado = true;
        }

    }

    // Verificar se o e-mail e valido
    public Boolean validaEmail(String email) {
        return email != null && email.contains("@");
    }

    public Boolean validaSenha(String senha){
        return senha.length() >= 8;
    }
}

