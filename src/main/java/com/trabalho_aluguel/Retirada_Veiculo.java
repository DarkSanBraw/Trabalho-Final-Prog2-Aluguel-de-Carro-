/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.trabalho_aluguel;

import com.trabalho_aluguel.dao.Dao;
import com.trabalho_aluguel.modelo.Motorista;
import com.trabalho_aluguel.modelo.Registro;
import com.trabalho_aluguel.modelo.Veiculo;
import java.io.IOException;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;

/**
 *
 * @author RichardRibeirodeGouv
 */
public class Retirada_Veiculo {
    
    @FXML
    private ComboBox<Veiculo> cbVeiculo;
    @FXML
    private ComboBox<Motorista> cbMotorista;
    @FXML
    private DatePicker dtRetirada;
    @FXML
    private DatePicker dtDevolucao;
    
    private Dao<Veiculo> veiculoDao;
    private Dao<Motorista> motoristaDao;
    private Dao<Registro> registroDao;

    @FXML
    public void initialize() {
       veiculoDao = new Dao<>(Veiculo.class);
       motoristaDao = new Dao<>(Motorista.class);
       registroDao = new Dao<>(Registro.class);
       
       cbMotorista.setItems(FXCollections.observableArrayList(motoristaDao.listarTodos()));
       cbVeiculo.setItems(FXCollections.observableArrayList(veiculoDao.listarTodos()));
    }
    @FXML
    public void gravar(){
        Registro registro = new Registro(
            cbMotorista.getValue(),
            cbVeiculo.getValue(),
            dtRetirada.getValue(),
            dtDevolucao.getValue());
            
            registroDao.inserir(registro);
            limpar();
    }
    @FXML
    public void limpar(){
        cbMotorista.setValue(null);
        cbVeiculo.setValue(null);
        dtRetirada.setValue(null);
        dtDevolucao.setValue(null);
    }
    
    @FXML
    public void voltar_menu ()throws IOException{
        App.setRoot("menu");
    }
}
