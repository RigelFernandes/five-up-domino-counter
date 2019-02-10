package com.fiveup.dominocounter.model;

/**
 * Created by goett on 22/11/17.
 */

public class Partida {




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
    private Integer jog1gold;
    private Integer jog1silver;
    private Integer jog1bronze;
    private Integer jog2gold;
    private Integer jog2silver;
    private Integer jog2bronze;
    private Integer jog3gold;
    private Integer jog3silver;
    private Integer jog3bronze;
    private Integer jog4gold;
    private Integer jog4silver;
    private Integer jog4bronze;


    public Partida() {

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

    public Long getPlacar1() {
        return placar1;
    }

    public void setPlacar1(Long placar1) {
        this.placar1 = placar1;
    }

    public Long getPlacar2() {
        return placar2;
    }

    public void setPlacar2(Long placar2) {
        this.placar2 = placar2;
    }

    public Integer getJog1gold() {
        return jog1gold;
    }

    public void setJog1gold(Integer jog1gold) {
        this.jog1gold = jog1gold;
    }

    public Integer getJog1silver() {
        return jog1silver;
    }

    public void setJog1silver(Integer jog1silver) { this.jog1silver = jog1silver; }

    public Integer getJog1bronze() {
        return jog1bronze;
    }

    public void setJog1bronze(Integer jog1bronze) { this.jog1bronze = jog1bronze; }

    public Integer getJog2gold() {
        return jog2gold;
    }

    public void setJog2gold(Integer jog2gold) {
        this.jog2gold = jog2gold;
    }

    public Integer getJog2silver() {
        return jog2silver;
    }

    public void setJog2silver(Integer jog2silver) { this.jog2silver = jog2silver; }

    public Integer getJog2bronze() {
        return jog2bronze;
    }

    public void setJog2bronze(Integer jog2bronze) { this.jog2bronze = jog2bronze; }

    public Integer getJog3gold() {
        return jog3gold;
    }

    public void setJog3gold(Integer jog3gold) {
        this.jog3gold = jog3gold;
    }

    public Integer getJog3silver() {
        return jog3silver;
    }

    public void setJog3silver(Integer jog3silver) { this.jog3silver = jog3silver; }

    public Integer getJog3bronze() {
        return jog3bronze;
    }

    public void setJog3bronze(Integer jog3bronze) { this.jog3bronze = jog3bronze; }

    public Integer getJog4gold() {
        return jog4gold;
    }

    public void setJog4gold(Integer jog4gold) {
        this.jog4gold = jog4gold;
    }

    public Integer getJog4silver() {
        return jog4silver;
    }

    public void setJog4silver(Integer jog4silver) { this.jog4silver = jog4silver; }

    public Integer getJog4bronze() {
        return jog4bronze;
    }

    public void setJog4bronze(Integer jog4bronze) { this.jog4bronze = jog4bronze; }

}
