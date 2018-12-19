package com.fiveup.dominocounter.model;

import android.util.Log;

import com.fiveup.dominocounter.config.ConfiguracaoFirebase;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.Exclude;

import java.util.HashMap;
import java.util.Map;

/**
 * Created by goett on 18/11/17.
 */

public class Usuario {
    private String id;
    private String nome;
    private String email;
    private String senha;
    private String avatar;
    private double pontos;

    public Usuario(){

    }

    public void salvar(){
        Log.d("usuario", getId());
        Log.d("usuario", getEmail());
        Log.d("usuario", getNome());
        Log.d("usuario", String.valueOf(getPontos()));
        DatabaseReference referenciaFirebase = ConfiguracaoFirebase.getFirebase();
        //referenciaFirebase.child("usuarios").child( getId() ).setValue( this );

        referenciaFirebase.child("usuarios").child( getId() ).child("nome").setValue(getNome());
        referenciaFirebase.child("usuarios").child( getId() ).child("email").setValue(getEmail());
        //referenciaFirebase.child("usuarios").child( getId() ).set( {pontos: 0} );

        //Map<String, Object> postValues = new HashMap<String,Object>();
        //postValues.put("pontos", pontos);
        //postValues.put("saldo", saldo);
        //referenciaFirebase.child("usuarios").child( getId() ).setValue(postValues);
        //postValues.put({pontos:0});

        //referenciaFirebase.child("usuarios").child( getId() ).set({pontos: 0,
        //saldo: 0})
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

    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public double getPontos() {
        return pontos;
    }

    public void setPontos(double pontos) {
        this.pontos = pontos;
    }

    @Exclude
    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }
}
