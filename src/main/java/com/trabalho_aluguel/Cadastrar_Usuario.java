/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.trabalho_aluguel;

import com.trabalho_aluguel.dao.Dao;
import com.trabalho_aluguel.modelo.Usuario;
import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

/**
 *
 * @author RichardRibeirodeGouv
 */
public class Cadastrar_Usuario {

    private Dao<Usuario> dao;

    @FXML
    private TextField nome;
    @FXML
    private TextField login;
    @FXML
    private PasswordField senha;
    @FXML
    private TextField codigo;

    @FXML
    public void initialize() {
        dao = new Dao(Usuario.class);
    }

    @FXML
    public void cadastrar_usuario() {
        try {
            if (nome.getText().isEmpty() || login.getText().isEmpty() || senha.getText().isEmpty() ||codigo.getText().isEmpty()) {
                mostrarAlerta("Preencha todos os campos antes de cadastrar o motorista.");
                return;
            }
            Usuario usuario = new Usuario(
                    nome.getText(),
                    login.getText(),
                    senha.getText(),
                    codigo.getText());

            String nomeLocal = nome.getText();
            String loginLocal = login.getText();
            String senhaLocal = senha.getText();
            String codigoLocal = codigo.getText();

            Usuario usuarioNome = dao.buscarPorChave("nome", nomeLocal);
            Usuario usuarioLogin = dao.buscarPorChave("login", loginLocal);
            Usuario usuarioCodigo = dao.buscarPorChave("codigo", senhaLocal);

            if (usuarioNome != null && usuario.getNome().equals(nomeLocal)) {
                mostrarAlerta("Já existe um usuário com esse nome.");
            } else if (usuarioLogin != null && usuarioLogin.getLogin().equals(loginLocal)) {
                mostrarAlerta("Já existe um usuário com esse login.");
            } else if (usuarioCodigo != null && usuarioCodigo.getCodigo().equals(codigoLocal)) {
                mostrarAlerta("Códigojá em uso.");
            } else {
                dao.inserir(usuario);
                mostrarInfo("Usuário cadastrado com sucesso!");
                Limpar_usuario();
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private void mostrarAlerta(String mensagem) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.show();
    }

    private void mostrarInfo(String mensagem) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.show();
    }

    @FXML
    public void Limpar_usuario() {
        nome.clear();
        login.clear();
        senha.clear();
        codigo.clear();
    }

    @FXML
    public void voltar_menu() throws IOException {
        App.setRoot("menu");
    }
}
