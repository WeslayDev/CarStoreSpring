package br.com.carstore.dto;

public class GreetingRequest {
    private String nome;
    private String modelo;

    public GreetingRequest() {
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
}
