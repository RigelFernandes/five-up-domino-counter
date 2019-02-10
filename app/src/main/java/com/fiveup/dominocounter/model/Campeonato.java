package com.fiveup.dominocounter.model;

/**
 * Created by rigel on 26/12/18.
 */

public class Campeonato {
    private String nome;
    private String owner;
    private Long inicio;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }

    public Long getInicio() {
        return inicio;
    }

    public void setInicio(Long inicio) {
        this.inicio = inicio;
    }
}