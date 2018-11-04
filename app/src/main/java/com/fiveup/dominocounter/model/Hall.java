package com.fiveup.dominocounter.model;

/**
 * Created by rigel on 04/11/18.
 */

public class Hall {
    private String nome;
    private Integer trophy;
    private Integer golden;
    private Integer silver;
    private Integer bronze;

    public Hall() {

    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Integer getTrophy() { return trophy; }

    public void setTrophy(Integer trophy) {
        this.trophy = trophy;
    }

    public Integer getGolden() { return golden; }

    public void setGolden(Integer golden) {
        this.golden = golden;
    }

    public Integer getSilver() {
        return silver;
    }

    public void setSilver(Integer silver) {
        this.silver = silver;
    }

    public Integer getBronze() {
        return bronze;
    }

    public void setBronze(Integer bronze) {
        this.bronze = bronze;
    }
}
