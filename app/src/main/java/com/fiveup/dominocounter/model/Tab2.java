package com.fiveup.dominocounter.model;

/**
 * Created by goett on 22/11/17.
 */

public class Tab2 {




    private String uid;


    private Boolean jogador1;
    private Boolean jogador2;
    private Boolean jogador3;
    private Boolean jogador4;
    private String placar1;
    private String placar2;
    private String status;

    public Tab2() {

    }
    public Boolean getJogador1() {
        return jogador1;
    }

    public void setJogador1(Boolean jogador1) {
        this.jogador1 = jogador1;
    }

    public Boolean getJogador2() {
        return jogador2;
    }

    public void setJogador2(Boolean jogador2) {
        this.jogador2 = jogador2;
    }

    public Boolean getJogador3() {
        return jogador3;
    }

    public void setJogador3(Boolean jogador3) {
        this.jogador3 = jogador3;
    }

    public Boolean getJogador4() {
        return jogador4;
    }

    public void setJogador4(Boolean jogador4) {
        this.jogador4 = jogador4;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getUid() {
        return uid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }


        public String getPlacar2() {
        return placar2;
    }

    public void setPlacar2(String placar2) {
        this.placar2 = placar2;
    }

    public String getPlacar1() {
        return placar1;
    }

    public void setPlacar1(String placar1) {
        this.placar1 = placar1;
    }
}
