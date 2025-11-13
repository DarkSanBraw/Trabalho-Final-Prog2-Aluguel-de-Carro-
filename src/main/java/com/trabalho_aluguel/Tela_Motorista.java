/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.trabalho_aluguel;

import com.trabalho_aluguel.dao.Dao;
import com.trabalho_aluguel.modelo.Motorista;
import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;

/**
 *
 * @author RichardRibeirodeGouv
 */
public class Tela_Motorista {

    private Dao<Motorista> dao;

    @FXML
    private TextField nome;
    @FXML
    private TextField cnh;
    @FXML
    private TextField setor;

    @FXML
    public void initialize() {
        dao = new Dao(Motorista.class);
    }

    @FXML
    public void cadastrar() {
        try {
            String nomeLocal = nome.getText();
            String cnhLocal = cnh.getText();
            String setorLocal = setor.getText();
            
            Motorista motoristaExistente = dao.buscarPorChave("cnh", cnhLocal);

            if (motoristaExistente != null && motoristaExistente.getCnh().equals(cnhLocal)) {
                mostrarAlertaErro("Já existe um motorista cadastrado com essa CNH.");
            } else {
                Motorista motorista = new Motorista(nomeLocal, cnhLocal, setorLocal);
                dao.inserir(motorista);
                mostrarAlertaSucesso("Motorista cadastrado com sucesso!");
                Limpar();
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private void mostrarAlertaErro(String mensagem) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.show();
    }

    private void mostrarAlertaSucesso(String mensagem) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.show();
    }
    
    @FXML
    public void Limpar() {
        nome.clear();
        cnh.clear();
        setor.clear();
    }
    
    @FXML
    public void voltar_menu ()throws IOException{
        App.setRoot("menu");
    }
}
