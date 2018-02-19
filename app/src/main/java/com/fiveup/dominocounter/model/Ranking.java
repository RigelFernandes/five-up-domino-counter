package com.fiveup.dominocounter.model;

/**
 * Created by goett on 27/11/17.
 */

public class Ranking {
    private String nome;
    private Integer pontos;

    public Ranking() {

    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Integer getPontos() {
        return pontos;
    }

    public void setPontos(Integer pontos) {
        this.pontos = pontos;
    }
}
