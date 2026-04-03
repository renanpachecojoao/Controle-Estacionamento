package com.example.controleestacionamento;

import java.time.LocalDateTime;

public class Registro {
    String codigo;
    Veiculo veiculo;
    LocalDateTime entrada;
    LocalDateTime saida;

    public Registro(String codigo, Veiculo veiculo) {
        this.codigo = codigo;
        this.veiculo = veiculo;
        this.entrada = LocalDateTime.now();
    }

    public void registrarSaida() {
        this.saida = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return "Código: " + codigo +
                "\n" + veiculo +
                "\nEntrada: " + entrada +
                "\nSaída: " + saida;
    }
}