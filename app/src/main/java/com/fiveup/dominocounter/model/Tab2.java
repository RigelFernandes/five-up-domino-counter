package com.fiveup.dominocounter.model;

/**
 * Created by goett on 22/11/17.
 */

public class Tab2 {




    private String uid;


    private String jogador1;
    private String jogador2;
    private String jogador3;
    private String jogador4;
    private Long placar1;
    private Long placar2;
    private String status;
    private Long tsinicial;
    private Long tsinicialelapsed;
    private Long tsfinal;

    public Tab2() {

    }

    public Long getTsinicial() {
        return tsinicial;
    }

    public void setTsinicial(Long tsinicial) { this.tsinicial = tsinicial; }

    public Long getTsinicialelapsed() {
        return tsinicialelapsed;
    }

    public void setTsinicialelapsed(Long tsinicialelapsed) { this.tsinicialelapsed = tsinicialelapsed; }

    public Long getTsfinal() {
        return tsfinal;
    }

    public void setTsfinal(Long tsfinal) {
        this.tsfinal = tsfinal;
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

    public String getJogador1() {
        return jogador1;
    }

    public void setJogador1(String jogador1) {
        this.jogador1 = jogador1;
    }

    public String getJogador2() {
        return jogador2;
    }

    public void setJogador2(String jogador2) {
        this.jogador2 = jogador2;
    }

    public String getJogador3() {
        return jogador3;
    }

    public void setJogador3(String jogador3) {
        this.jogador3 = jogador3;
    }

    public String getJogador4() {
        return jogador4;
    }

    public void setJogador4(String jogador4) {
        this.jogador4 = jogador4;
    }

    public Long getPlacar2() {
        return placar2;
    }

    public void setPlacar2(Long placar2) {
        this.placar2 = placar2;
    }

    public Long getPlacar1() {
        return placar1;
    }

    public void setPlacar1(Long placar1) {
        this.placar1 = placar1;
    }


}
