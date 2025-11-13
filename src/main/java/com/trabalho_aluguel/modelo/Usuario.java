/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.trabalho_aluguel.modelo;

/**
 *
 * @author RichardRibeirodeGouv
 */
public class Usuario {

    private String login;
    private String senha;
    private String nome;
    private String codigo;

    public Usuario() {
        this.login = "";
        this.senha = "";
        this.nome = "";
        this.codigo = "";
    }

    public Usuario(String nome, String login, String senha, String codigo) {
    this.nome = nome;
    this.login = login;
    this.senha = senha;
    this.codigo = codigo;
}

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
