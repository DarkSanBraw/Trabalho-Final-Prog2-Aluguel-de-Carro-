/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.trabalho_aluguel;

import com.trabalho_aluguel.dao.Dao;
import com.trabalho_aluguel.modelo.Veiculo;
import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.TextField;

/**
 *
 * @author RichardRibeirodeGouv
 */
public class Cadastrar_Veiculo {

    private Dao<Veiculo> dao;

    @FXML
    private TextField placa;
    @FXML
    private TextField marca;
    @FXML
    private TextField modelo;

    @FXML
    public void initialize() {
        dao = new Dao(Veiculo.class);
    }

    @FXML
    public void cadastrar_veiculo() {
        try {
            if (placa.getText().isEmpty() || marca.getText().isEmpty() || modelo.getText().isEmpty()) {
                mostrarAlerta("Todos os campos devem ser preenchidos!");
                return;
            }

            Veiculo veiculo = new Veiculo(
                    placa.getText(),
                    marca.getText(),
                    modelo.getText());

            String placaLocal = placa.getText();
            Veiculo local = dao.buscarPorChave("placa", placaLocal);

            if (local != null && veiculo.getPlaca().equals(placaLocal)) {
                mostrarAlerta("Já existe um veiculo com essa placa");
                return;
            }

            dao.inserir(veiculo);
            mostrarInfo("Veículo cadastrado com sucesso!");
            limpar_veiculo();

        } catch (Exception e) {
            mostrarAlerta("Erro ao cadastrar o veículo" + e.getMessage());
            e.getStackTrace();
        }
    }

    private void mostrarAlerta(String mensagem) {
        Alert alert = new Alert(AlertType.ERROR);
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.show();
    }

    private void mostrarInfo(String mensagem) {
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.show();
    }

    @FXML
    public void limpar_veiculo() {
        placa.clear();
        marca.clear();
        modelo.clear();
    }

    @FXML
    public void voltar_menu() throws IOException {
        App.setRoot("menu");
    }
}
