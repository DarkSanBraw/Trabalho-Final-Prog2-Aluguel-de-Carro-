/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.trabalho_aluguel;

import com.trabalho_aluguel.modelo.Usuario;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import com.trabalho_aluguel.dao.Dao;
import java.io.IOException;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;

/**
 *
 * @author RichardRibeirodeGouv
 */
public class Tela_Inicial {
    
    Dao<Usuario> dao;
    
    @FXML 
    private TextField login;
    
    @FXML
    private PasswordField senha;
    
    @FXML
    public void initialize() {
        dao = new Dao(Usuario.class);
    }
    
    @FXML
    public void verificar_login() throws IOException{
        String loginLocal = login.getText();
        String senhaLocal = senha.getText();
        
        if (loginLocal.isEmpty() || senhaLocal.isEmpty()) {
            mostrarAlerta("Por favor, preencha todos os campos antes de continuar!");
            return; 
        }
         try {

            Usuario usuario = dao.buscarPorChave("login", loginLocal);

            if (usuario != null && usuario.getSenha().equals(senhaLocal)) {
                voltar_menu();
                
            } else {
                mostrarAlerta("Usuário ou senha incorretos!");
            }

        } catch (Exception e) {
            mostrarAlerta("Ocorreu um erro ao tentar fazer login." + e.getMessage());
            e.getStackTrace();
        }
    }
    private void mostrarAlerta(String mensagem) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.show();
    }
    
    @FXML
    public void voltar_menu ()throws IOException{
        App.setRoot("menu");
    }
    
}

