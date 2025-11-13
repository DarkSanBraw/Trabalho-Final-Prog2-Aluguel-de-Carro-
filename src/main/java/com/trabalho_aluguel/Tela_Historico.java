/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.trabalho_aluguel;

import com.trabalho_aluguel.dao.Dao;
import com.trabalho_aluguel.modelo.Registro;
import com.trabalho_aluguel.modelo.Veiculo;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

/**
 *
 * @author RichardRibeirodeGouv
 */
public class Tela_Historico {
    private Dao<Registro> daoRegistro;
    private List<Registro> registros;
    private Dao<Veiculo> daoVeiculo;
    
    @FXML
    private TableView<Registro> tabelaRegistro;
    @FXML
    private ComboBox<Veiculo> cbVeiculo;
    @FXML
    private TableColumn<Registro, String> colunaNome;
    @FXML
    private TableColumn<Registro, String> colunaCNH;
    @FXML
    private TableColumn<Registro, String> colunaVeiculo;
    @FXML
    private TableColumn<Registro, String> colunaPlaca;
    @FXML
    private TableColumn<Registro, LocalDate> colunaRetirada;
    @FXML
    private TableColumn<Registro, LocalDate> colunaDevolucao;
    
    @FXML
    public void initialize (){
        daoRegistro = new Dao<>(Registro.class);
        daoVeiculo = new Dao<>(Veiculo.class);
        registros = new ArrayList();
        registros = daoRegistro.listarTodos();
        
        cbVeiculo.setItems(FXCollections.observableArrayList(daoVeiculo.listarTodos()));
        
        colunaNome.setCellValueFactory(e ->{
            return new SimpleStringProperty(e.getValue().getMotorista().getNome());
        });
        colunaCNH.setCellValueFactory(e ->{
            return new SimpleStringProperty(e.getValue().getMotorista().getCnh());
        });
        colunaVeiculo.setCellValueFactory(e ->{
            return new SimpleStringProperty(e.getValue().getVeiculo().getModelo());
        });
        colunaPlaca.setCellValueFactory(e ->{
            return new SimpleStringProperty(e.getValue().getVeiculo().getPlaca());
        });
        colunaRetirada.setCellValueFactory(e ->{
            return new SimpleObjectProperty(e.getValue().getRetirada());
        });
        colunaDevolucao.setCellValueFactory(e ->{
            return new SimpleObjectProperty(e.getValue().getDevolucao());
        });
        tabelaRegistro.setItems(FXCollections.observableArrayList(registros));
        
        
    }
    @FXML
    public void atualizar_tela(){
        registros = daoRegistro.filtrar("veiculo.placa", cbVeiculo.getValue().getPlaca());
        tabelaRegistro.setItems(FXCollections.observableArrayList(registros));
    }
    
    @FXML
    public void voltar_menu ()throws IOException{
        App.setRoot("menu");
    }
}
