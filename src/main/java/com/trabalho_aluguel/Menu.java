/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.trabalho_aluguel;

import java.io.IOException;
import javafx.fxml.FXML;

/**
 *
 * @author RichardRibeirodeGouv
 */


public class Menu {
    @FXML
    private void encerrar_login() throws IOException {
        App.setRoot("Tela_inicial");
    }

    @FXML
    private void cadastrar_veiculo() throws IOException {
        App.setRoot("cadastro_veiculo");
    }

    @FXML
    private void historico() throws IOException {
        App.setRoot("tela_historico");
    }

    @FXML
    private void cadastrar_usuario() throws IOException {
        App.setRoot("cadastro_usuario");
    }

    @FXML
    private void cadastrar_motorista() throws IOException {
        App.setRoot("cadastro_motorista");
    }

    @FXML
    private void solicitacao() throws IOException {
        App.setRoot("retirada_veiculo");
    }
    @FXML
    private void usuarios_registrados() throws IOException {
        App.setRoot("registro_usuarios");
    }
     @FXML
    private void veiculos_registrados() throws IOException {
        App.setRoot("registro_carros");
    }
     @FXML
    private void motoristas_registrados() throws IOException {
        App.setRoot("registro_motorista");
    }
}
