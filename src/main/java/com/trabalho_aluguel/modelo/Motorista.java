/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.trabalho_aluguel.modelo;

/**
 *
 * @author RichardRibeirodeGouv
 */
public class Motorista {
    private String nome;
    private String cnh;
    private String setor;

    public Motorista(){
        this.nome = "";
        this.cnh = null;
        this.setor = "";
    }
    public Motorista( String nome, String cnh, String setor) {
        this.nome = nome;
        this.cnh = cnh;
        this.setor = setor;
    }

    @Override
    public String toString() {
        return  nome + " - cnh:" + cnh;
    }
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public String getCnh() {
        return cnh;
    }

    public void setCnh(String cnh) {
        this.cnh = cnh;
    }
    
    public String getSetor() {
        return setor;
    }

    public void setSetor(String setor) {
        this.setor = setor;
    }
    
    
}
