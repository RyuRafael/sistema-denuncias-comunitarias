package com.sistema.denuncias.domain.entities;

import com.sistema.denuncias.domain.enums.TipoUsuario;
import com.sistema.denuncias.domain.usecases.CriarContaInput;

public class Usuario {

    private Long id;
    private String nome;
    private String email;
    private String senha;
    private String cep;
    private boolean bloqueado;
    private TipoUsuario tipo;

    public Usuario(String nome, String email, String senha, String cep, TipoUsuario tipo, boolean bloqueado) {

        if(!validaEmail()){
            throw new RuntimeException("E-mail inválido");
        }
        if(!validaSenha()){
            throw new RuntimeException("Senha inválido");
        }

        this.id = id;
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.cep = cep;
        this.bloqueado = bloqueado;
        this.tipo = tipo;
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

    // Verificar se o e-mail e valido
    public Boolean validaEmail() {
       return email != null && email.contains("@");
    }

    public Boolean validaSenha(){
      return senha.length() > 8;
    }
}

