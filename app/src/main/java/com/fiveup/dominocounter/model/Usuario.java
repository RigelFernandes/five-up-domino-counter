package com.fiveup.dominocounter.model;

import android.util.Log;

import com.fiveup.dominocounter.config.ConfiguracaoFirebase;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.Exclude;

/**
 * Created by goett on 18/11/17.
 */

public class Usuario {
    private String id;
    private String nome;
    private String email;
    private String senha;
    private Integer pontos;

    public Usuario(){

    }

    public void salvar(){
        Log.d("usuario", getId());
        Log.d("usuario", getEmail());
        Log.d("usuario", getNome());
        DatabaseReference referenciaFirebase = ConfiguracaoFirebase.getFirebase();
        referenciaFirebase.child("usuarios").child( getId() ).setValue( this );
    }

    public Integer getPontos() {
        return pontos;
    }

    public void setPontos(Integer pontos) {
        this.pontos = pontos;
    }

    @Exclude
    public String getId() {
        return id;
    }

    public void setId(String id) {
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

    @Exclude
    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }
}
