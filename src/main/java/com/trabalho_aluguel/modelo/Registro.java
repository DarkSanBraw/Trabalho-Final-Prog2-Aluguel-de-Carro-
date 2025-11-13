/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.trabalho_aluguel.modelo;

import java.time.LocalDate;

/**
 *
 * @author RichardRibeirodeGouv
 */
public class Registro {
    private Motorista motorista;
    private Veiculo veiculo;
    private LocalDate retirada;
    private LocalDate devolucao;

    public Registro() {
    }

    public Registro(Motorista motorista, Veiculo veiculo, LocalDate retirada, LocalDate devolução) {
        this.motorista = motorista;
        this.veiculo = veiculo;
        this.retirada = retirada;
        this.devolucao = devolução;
    }

    public Motorista getMotorista() {
        return motorista;
    }

    public Veiculo getVeiculo() {
        return veiculo;
    }

    public LocalDate getRetirada() {
        return retirada;
    }

    public LocalDate getDevolucao() {
        return devolucao;
    }

    public void setMotorista(Motorista motorista) {
        this.motorista = motorista;
    }

    public void setVeiculo(Veiculo veiculo) {
        this.veiculo = veiculo;
    }

    public void setRetirada(LocalDate retirada) {
        this.retirada = retirada;
    }

    public void setDevolucao(LocalDate devolucao) {
        this.devolucao = devolucao;
    }
    
    
}
