package com.fiveup.dominocounter.model;

/**
 * Created by goett on 27/11/17.
 */

public class Ranking {
    private String nome;
    private Integer pontos;
    private Integer capotepro;
    private Integer capotecontra;
    private Integer partidaganha;
    private Integer partidaperdida;
    private Integer placarpro;
    private Integer placarcontra;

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

    public Integer getCapotepro() {
        return capotepro;
    }

    public void setCapotepro(Integer capotepro) {
        this.capotepro = capotepro;
    }

    public Integer getCapotecontra() {
        return capotecontra;
    }

    public void setCapotecontra(Integer capotecontra) {
        this.capotecontra = capotecontra;
    }

    public Integer getPartidaganha() {
        return partidaganha;
    }

    public void setPartidaganha(Integer partidaganha) {
        this.partidaganha = partidaganha;
    }

    public Integer getPartidaperdida() {
        return partidaperdida;
    }

    public void setPartidaperdida(Integer partidaperdida) {
        this.partidaperdida = partidaperdida;
    }

    public Integer getPlacarpro() {
        return placarpro;
    }

    public void setPlacarpro(Integer placarpro) {
        this.placarpro = placarpro;
    }

    public Integer getPlacarcontra() {
        return placarcontra;
    }

    public void setPlacarcontra(Integer placarcontra) {
        this.placarcontra = placarcontra;
    }

}
