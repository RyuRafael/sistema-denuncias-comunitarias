package com.sistema.denuncias.domain.entities;

public class Localizacao {

    private String localizacao;
    private double autitude;
    private double longitude;
    private String endereco;

    public Localizacao(double autitude, double longitude) {
        this.autitude = autitude;
        this.longitude = longitude;
    }

    public String getLocalizacao() {
        return localizacao;
    }

    public void setLocalizacao(String localizacao) {
        this.localizacao = localizacao;
    }

    public double getAutitude() {
        return autitude;
    }

    public void setAutitude(double autitude) {
        this.autitude = autitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }
}
