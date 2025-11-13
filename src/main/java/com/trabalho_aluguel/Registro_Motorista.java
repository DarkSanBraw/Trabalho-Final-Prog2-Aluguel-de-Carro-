/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.trabalho_aluguel;

import com.trabalho_aluguel.dao.Dao;
import com.trabalho_aluguel.modelo.Motorista;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

/**
 *
 * @author RichardRibeirodeGouv
 */
public class Registro_Motorista {
    
    private List<Motorista> registros;
    private Dao<Motorista> daoMotorista;

    @FXML
    private TableView<Motorista> tabelaRegistro;
    @FXML
    private TableColumn<Motorista, String> colunaNome;
    @FXML
    private TableColumn<Motorista, String> colunaSetor;
    @FXML
    private TableColumn<Motorista, String> colunaCnh;

    @FXML
    public void initialize() {
        daoMotorista = new Dao<>(Motorista.class);
        registros = new ArrayList<>();
        registros = daoMotorista.listarTodos();

        colunaNome.setCellValueFactory(e ->{
            return new SimpleStringProperty(e.getValue().getNome());
        });
        colunaSetor.setCellValueFactory(e ->{
            return new SimpleStringProperty(e.getValue().getSetor());
        });
        colunaCnh.setCellValueFactory(e ->{
            return new SimpleStringProperty(e.getValue().getCnh());
        });

        tabelaRegistro.setItems(FXCollections.observableArrayList(registros));
    }

    @FXML
    public void voltar_menu() throws IOException {
        App.setRoot("menu");
    }
}
