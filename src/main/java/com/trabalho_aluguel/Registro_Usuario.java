/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.trabalho_aluguel;

import com.trabalho_aluguel.dao.Dao;
import com.trabalho_aluguel.modelo.Usuario;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

/**
 *
 * @author RichardRibeirodeGouv
 */
public class Registro_Usuario {
    private List<Usuario> registros;
    private Dao<Usuario> daoUsuario;
    
    @FXML
    private TableView<Usuario> tabelaRegistro;
    @FXML
    private TableColumn<Usuario, String> colunaNome;
    @FXML
    private TableColumn<Usuario, String> colunaLogin;
    @FXML
    private TableColumn<Usuario, String> colunaCodigo;
    
    @FXML
    public void initialize (){
        daoUsuario = new Dao<>(Usuario.class);
        registros = new ArrayList();
        registros = daoUsuario.listarTodos();
        
        colunaNome.setCellValueFactory(e ->{
            return new SimpleStringProperty(e.getValue().getNome());
        });
        colunaLogin.setCellValueFactory(e ->{
            return new SimpleStringProperty(e.getValue().getLogin());
        });
        colunaCodigo.setCellValueFactory(e ->{
            return new SimpleStringProperty(e.getValue().getCodigo());
        });
        
        tabelaRegistro.setItems(FXCollections.observableArrayList(registros));
    }
     
    @FXML
    public void voltar_menu ()throws IOException{
        App.setRoot("menu");
    }
            
}
