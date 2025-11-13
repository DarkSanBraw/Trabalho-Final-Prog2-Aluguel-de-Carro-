/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.trabalho_aluguel;

import com.trabalho_aluguel.dao.Dao;
import com.trabalho_aluguel.modelo.Veiculo;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class Registro_Veiculo {

    private List<Veiculo> registros;
    private Dao<Veiculo> daoCarro;

    @FXML
    private TableView<Veiculo> tabelaRegistro;
    @FXML
    private TableColumn<Veiculo, String> colunaMarca;
    @FXML
    private TableColumn<Veiculo, String> colunaModelo;
    @FXML
    private TableColumn<Veiculo, String> colunaPlaca;

    @FXML
    public void initialize() {
        daoCarro = new Dao<>(Veiculo.class);
        registros = new ArrayList<>();
        registros = daoCarro.listarTodos();

        colunaMarca.setCellValueFactory(e ->{
            return new SimpleStringProperty(e.getValue().getMarca());
        });
        colunaModelo.setCellValueFactory(e ->{
            return new SimpleStringProperty(e.getValue().getModelo());
        });
        colunaPlaca.setCellValueFactory(e ->{
            return new SimpleStringProperty(e.getValue().getPlaca());
        });

        tabelaRegistro.setItems(FXCollections.observableArrayList(registros));
    }

    @FXML
    public void voltar_menu() throws IOException {
        App.setRoot("menu");
    }
}
